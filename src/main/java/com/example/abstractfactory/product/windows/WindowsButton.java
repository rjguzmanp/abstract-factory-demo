package com.example.abstractfactory.product.windows;

import com.example.abstractfactory.product.Button;

public class WindowsButton implements Button {
    @Override
    public void paint() {
        System.out.println("Rendering a Windows button");
    }
}
