package dev.hwdef;

import com.intellij.lexer.Lexer;
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighter;
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase;
import com.intellij.openapi.fileTypes.SyntaxHighlighterFactory;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public final class HwdefHighlighter extends SyntaxHighlighterFactory {
    @Override
    public @NotNull SyntaxHighlighter getSyntaxHighlighter(Project project, VirtualFile file) {
        return new SyntaxHighlighterBase() {
            @Override
            public @NotNull Lexer getHighlightingLexer() {
                return new HwdefLexer();
            }

            @Override
            public TextAttributesKey @NotNull [] getTokenHighlights(IElementType tokenType) {
                return pack(COLORS.get(tokenType));
            }
        };
    }

    private static final Map<IElementType, TextAttributesKey> COLORS = Map.of(
            HwdefLexer.COMMENT, color("COMMENT", DefaultLanguageHighlighterColors.LINE_COMMENT),
            HwdefLexer.DIRECTIVE, color("DIRECTIVE", DefaultLanguageHighlighterColors.KEYWORD),
            HwdefLexer.PIN, color("PIN", DefaultLanguageHighlighterColors.CONSTANT),
            HwdefLexer.NUMBER, color("NUMBER", DefaultLanguageHighlighterColors.NUMBER),
            HwdefLexer.STRING, color("STRING", DefaultLanguageHighlighterColors.STRING),
            HwdefLexer.PUNCTUATION, color("PUNCTUATION", DefaultLanguageHighlighterColors.PARENTHESES)
    );

    private static TextAttributesKey color(String name, TextAttributesKey fallback) {
        return TextAttributesKey.createTextAttributesKey("ARDUPILOT_HWDEF_" + name, fallback);
    }
}
