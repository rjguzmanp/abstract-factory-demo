package com.example.abstractfactory.app;

import com.example.abstractfactory.factory.GUIFactory;
import com.example.abstractfactory.factory.MacFactory;
import com.example.abstractfactory.factory.WindowsFactory;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Select the desired operating system from user input
            System.out.println("Select the operating system (1 for Windows, 2 for Mac): ");

            int choice = Integer.parseInt(scanner.nextLine().trim());

            GUIFactory factory;
            if (choice == 1) {
                factory = new WindowsFactory();
            } else if (choice == 2) {
                factory = new MacFactory();
            } else {
                System.out.println("Invalid selection. Please enter 1 or 2.");
                System.exit(1);
                return;
            }

            Application app = new Application(factory);
            app.paint();
        } catch (NumberFormatException e) {
            System.out.println("Invalid selection. Please enter 1 or 2.");
            System.exit(1);
        } finally {
            scanner.close();
        }
    }
}
