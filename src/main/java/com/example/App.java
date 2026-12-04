package com.example;

import com.example.api.Calculator;
import com.example.api.Greeter;
import com.example.impl.DefaultGreeter;
import com.example.impl.EmailNotifier;
import com.example.impl.SimpleCalculator;
import com.example.internal.Notifier;

public class App {

    public static void main(String[] args) {
        Greeter greeter = new DefaultGreeter();
        Calculator calculator = new SimpleCalculator();

        System.out.println(greeter.greet("World"));
        System.out.println("2 + 3 = " + calculator.add(2, 3));

        Notifier notifier = new EmailNotifier();
        System.out.println(notifier.notify("bob@example.com", "Build finished"));
    }
}
