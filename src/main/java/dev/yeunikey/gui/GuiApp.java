package dev.yeunikey.gui;

import dev.yeunikey.Application;
import dev.yeunikey.gui.factories.MacFactory;
import dev.yeunikey.gui.factories.WindowsFactory;
import dev.yeunikey.gui.models.App;
import dev.yeunikey.gui.models.interfaces.GUIFactory;

public class GuiApp implements Application {

    @Override
    public void start() {
        GUIFactory factory;

        factory = new WindowsFactory();
        App winApp = new App(factory);
        winApp.renderUI();

        factory = new MacFactory();
        App macApp = new App(factory);
        macApp.renderUI();
    }

}
