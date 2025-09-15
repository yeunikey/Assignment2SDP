package dev.yeunikey;

import dev.yeunikey.gui.GuiApp;
import dev.yeunikey.logistics.LogisticsApp;

public class Main {

    public static void main(String[] args) {

        GuiApp guiApp = new GuiApp();
        guiApp.start();

        LogisticsApp logisticsApp = new LogisticsApp();
        logisticsApp.start();

    }

}