package dev.yeunikey.gui.models;

import dev.yeunikey.gui.models.interfaces.Checkbox;

public class MacCheckbox implements Checkbox {

    @Override
    public void paint() {
        System.out.println("Render a checkbox in macOS style.");
    }

}
