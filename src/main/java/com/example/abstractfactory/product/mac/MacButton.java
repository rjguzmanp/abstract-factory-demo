package com.example.abstractfactory.product.mac;

import com.example.abstractfactory.product.Button;

public class MacButton implements Button {
    @Override
    public void paint() {
        System.out.println("Rendering a Mac button");
    }
}
