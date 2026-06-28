package com.example.abstractfactory;

public class MacButton implements Button {
    @Override
    public void paint() {
        System.out.println("Rendering a Mac button");
    }
}
