package dev.yeunikey.gui.factories;

import dev.yeunikey.gui.models.WindowsButton;
import dev.yeunikey.gui.models.WindowsCheckbox;
import dev.yeunikey.gui.models.interfaces.Button;
import dev.yeunikey.gui.models.interfaces.Checkbox;
import dev.yeunikey.gui.models.interfaces.GUIFactory;

public class WindowsFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }

}