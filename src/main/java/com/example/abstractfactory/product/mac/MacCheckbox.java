package com.example.abstractfactory.product.mac;

import com.example.abstractfactory.product.Checkbox;

public class MacCheckbox implements Checkbox {
    @Override
    public void paint() {
        System.out.println("Rendering a Mac checkbox");
    }
}
