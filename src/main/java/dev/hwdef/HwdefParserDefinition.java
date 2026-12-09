package dev.hwdef;

import com.intellij.extapi.psi.PsiFileBase;
import com.intellij.lang.ASTNode;
import com.intellij.lang.ParserDefinition;
import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiParser;
import com.intellij.lexer.Lexer;
import com.intellij.openapi.fileTypes.FileType;
import com.intellij.openapi.project.Project;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.FileViewProvider;
import com.intellij.psi.tree.IFileElementType;
import com.intellij.psi.tree.TokenSet;
import org.jetbrains.annotations.NotNull;

public final class HwdefParserDefinition implements ParserDefinition {
    private static final IFileElementType FILE = new IFileElementType(HwdefFileType.LANGUAGE);

    @Override public @NotNull Lexer createLexer(Project project) { return new HwdefLexer(); }

    @Override
    public @NotNull PsiParser createParser(Project project) {
        return (root, builder) -> {
            PsiBuilder.Marker file = builder.mark();
            while (!builder.eof()) {
                builder.advanceLexer();
            }
            file.done(root);
            return builder.getTreeBuilt();
        };
    }

    @Override public @NotNull IFileElementType getFileNodeType() { return FILE; }
    @Override public @NotNull TokenSet getCommentTokens() { return TokenSet.create(HwdefLexer.COMMENT); }
    @Override public @NotNull TokenSet getStringLiteralElements() { return TokenSet.create(HwdefLexer.STRING); }

    @Override
    public @NotNull PsiElement createElement(ASTNode node) {
        throw new IllegalArgumentException("Unexpected composite node: " + node.getElementType());
    }

    @Override
    public @NotNull PsiFile createFile(@NotNull FileViewProvider viewProvider) {
        return new PsiFileBase(viewProvider, HwdefFileType.LANGUAGE) {
            @Override public @NotNull FileType getFileType() { return HwdefFileType.INSTANCE; }
        };
    }
}
