package com.example.abstractfactory.app;

import com.example.abstractfactory.factory.GUIFactory;
import com.example.abstractfactory.factory.WindowsFactory;

public class Main {
    public static void main(String[] args) {
        GUIFactory factory = new WindowsFactory();
        Application app = new Application(factory);
        app.paint();
    }
}
