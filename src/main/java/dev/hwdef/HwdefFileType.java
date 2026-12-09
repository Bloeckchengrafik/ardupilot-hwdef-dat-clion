package dev.hwdef;

import com.intellij.icons.AllIcons;
import com.intellij.lang.Language;
import com.intellij.openapi.fileTypes.LanguageFileType;
import org.jetbrains.annotations.NotNull;

import javax.swing.Icon;

public final class HwdefFileType extends LanguageFileType {
    static final Language LANGUAGE = new Language("ArduPilotHwdef") {};
    public static final HwdefFileType INSTANCE = new HwdefFileType();

    private HwdefFileType() {
        super(LANGUAGE);
    }

    @Override public @NotNull String getName() { return "ArduPilot Hwdef"; }
    @Override public @NotNull String getDescription() { return "ArduPilot hardware definition"; }
    @Override public @NotNull String getDefaultExtension() { return "dat"; }
    @Override public Icon getIcon() { return AllIcons.FileTypes.Config; }
}
