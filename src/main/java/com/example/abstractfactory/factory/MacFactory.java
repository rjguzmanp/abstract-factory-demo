package com.example.abstractfactory.factory;

import com.example.abstractfactory.product.Button;
import com.example.abstractfactory.product.Checkbox;
import com.example.abstractfactory.product.mac.MacButton;
import com.example.abstractfactory.product.mac.MacCheckbox;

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
