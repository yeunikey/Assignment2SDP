package dev.yeunikey.gui.models;

import dev.yeunikey.gui.models.interfaces.Button;

public class MacButton implements Button {

    @Override
    public void paint() {
        System.out.println("Render a button in macOS style.");
    }

}
