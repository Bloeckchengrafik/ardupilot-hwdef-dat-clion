package dev.hwdef;

import com.intellij.lexer.LexerBase;
import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IElementType;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class HwdefLexer extends LexerBase {
    static final IElementType COMMENT = token("COMMENT");
    static final IElementType DIRECTIVE = token("DIRECTIVE");
    static final IElementType PIN = token("PIN");
    static final IElementType NUMBER = token("NUMBER");
    static final IElementType STRING = token("STRING");
    static final IElementType WORD = token("WORD");
    static final IElementType PUNCTUATION = token("PUNCTUATION");

    private static final int LINE_START = 0;
    private static final int ARGUMENTS = 1;
    private static final int INCLUDE_PATH = 2;

    private static final Pattern TOKENS = Pattern.compile(
            "(?<newline>\\r\\n|[\\r\\n])|(?<space>[ \\t\\f]+)|(?<comment>#[^\\r\\n]*)"
            + "|(?<string>\"(?:\\\\[^#\\r\\n]|[^\"\\\\#\\r\\n])*+\"?|'(?:\\\\[^#\\r\\n]|[^'\\\\#\\r\\n])*+'?)"
            + "|(?<punct>[(),])|(?<word>[^\\s#\"'(),]+)|(?s:.)");
    private static final Pattern PINS = Pattern.compile("P[A-K](?:[0-9]|1[0-5])");
    private static final Pattern NUMBERS = Pattern.compile(
            "[+-]?(?:0[xX][\\da-fA-F]+|0[bB][01]+|(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?)[uUlLfF]*");

    private CharSequence buffer;
    private Matcher matcher;
    private int endOffset;
    private int start;
    private int end;
    private int state;
    private int nextState;
    private IElementType type;

    private static IElementType token(String name) {
        return new IElementType(name, HwdefFileType.LANGUAGE);
    }

    @Override
    public void start(CharSequence buffer, int startOffset, int endOffset, int initialState) {
        this.buffer = buffer;
        this.matcher = TOKENS.matcher(buffer);
        this.endOffset = endOffset;
        start = startOffset;
        state = initialState;
        locateToken();
    }

    private void locateToken() {
        end = start;
        type = null;
        nextState = state;
        if (start >= endOffset) {
            return;
        }

        matcher.region(start, endOffset);
        if (!matcher.lookingAt()) {
            throw new IllegalStateException("No token at " + start);
        }
        end = matcher.end();
        if (matcher.start("newline") >= 0) {
            type = TokenType.WHITE_SPACE;
            nextState = LINE_START;
        } else if (matcher.start("space") >= 0) {
            type = TokenType.WHITE_SPACE;
        } else if (matcher.start("comment") >= 0) {
            type = COMMENT;
        } else if (matcher.start("string") >= 0) {
            type = STRING;
            nextState = ARGUMENTS;
        } else if (matcher.start("punct") >= 0) {
            type = PUNCTUATION;
            nextState = ARGUMENTS;
        } else {
            classifyWord();
        }
    }

    private void classifyWord() {
        String word = matcher.group();
        nextState = ARGUMENTS;
        if (state == INCLUDE_PATH) {
            type = STRING;
        } else if (PINS.matcher(word).matches()) {
            type = PIN;
        } else if (NUMBERS.matcher(word).matches()) {
            type = NUMBER;
        } else if (state == LINE_START) {
            type = DIRECTIVE;
            if (word.equals("include")) {
                nextState = INCLUDE_PATH;
            }
        } else {
            type = WORD;
        }
    }

    @Override
    public void advance() {
        start = end;
        state = nextState;
        locateToken();
    }

    @Override public int getState() { return state; }
    @Override public IElementType getTokenType() { return type; }
    @Override public int getTokenStart() { return start; }
    @Override public int getTokenEnd() { return end; }
    @Override public CharSequence getBufferSequence() { return buffer; }
    @Override public int getBufferEnd() { return endOffset; }
}
