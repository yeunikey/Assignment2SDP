package dev.yeunikey.gui.models;

import dev.yeunikey.gui.models.interfaces.Button;
import dev.yeunikey.gui.models.interfaces.Checkbox;
import dev.yeunikey.gui.models.interfaces.GUIFactory;

public class App {

    private final Button button;
    private final Checkbox checkbox;

    public App(GUIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void renderUI() {
        button.paint();
        checkbox.paint();
    }

}
