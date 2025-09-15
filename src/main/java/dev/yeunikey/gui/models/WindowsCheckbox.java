package dev.yeunikey.gui.models;

import dev.yeunikey.gui.models.interfaces.Checkbox;

public class WindowsCheckbox implements Checkbox {

    @Override
    public void paint() {
        System.out.println("Render a checkbox in Windows style.");
    }

}