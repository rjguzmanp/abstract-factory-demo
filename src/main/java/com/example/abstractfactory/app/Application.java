package com.example.abstractfactory.app;

import com.example.abstractfactory.factory.GUIFactory;
import com.example.abstractfactory.product.Button;
import com.example.abstractfactory.product.Checkbox;

public class Application {
    private final Button button;
    private final Checkbox checkbox;

    public Application(GUIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void paint() {
        button.paint();
        checkbox.paint();
    }
}
