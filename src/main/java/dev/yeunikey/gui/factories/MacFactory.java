package dev.yeunikey.gui.factories;

import dev.yeunikey.gui.models.MacButton;
import dev.yeunikey.gui.models.MacCheckbox;
import dev.yeunikey.gui.models.interfaces.Button;
import dev.yeunikey.gui.models.interfaces.Checkbox;
import dev.yeunikey.gui.models.interfaces.GUIFactory;

public class MacFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }

}
