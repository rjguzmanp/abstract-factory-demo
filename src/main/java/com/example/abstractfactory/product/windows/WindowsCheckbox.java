package com.example.abstractfactory.product.windows;

import com.example.abstractfactory.product.Checkbox;

public class WindowsCheckbox implements Checkbox {
    @Override
    public void paint() {
        System.out.println("Rendering a Windows checkbox");
    }
}
