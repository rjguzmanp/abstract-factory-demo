package com.example.abstractfactory.factory;

import com.example.abstractfactory.product.Button;
import com.example.abstractfactory.product.Checkbox;
import com.example.abstractfactory.product.windows.WindowsButton;
import com.example.abstractfactory.product.windows.WindowsCheckbox;

public class WindowsFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}
