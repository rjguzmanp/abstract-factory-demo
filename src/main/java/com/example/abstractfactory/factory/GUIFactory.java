package com.example.abstractfactory.factory;

import com.example.abstractfactory.product.Button;
import com.example.abstractfactory.product.Checkbox;

public interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}
