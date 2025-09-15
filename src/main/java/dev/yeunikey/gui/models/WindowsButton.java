package dev.yeunikey.gui.models;

import dev.yeunikey.gui.models.interfaces.Button;

public class WindowsButton implements Button {

    @Override
    public void paint() {
        System.out.println("Render a button in Windows style.");
    }

}
