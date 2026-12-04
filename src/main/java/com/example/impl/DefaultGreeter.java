package com.example.impl;

import com.example.api.Greeter;

public class DefaultGreeter implements Greeter {

    @Override
    public String greet(String name) {
        return "Hello, " + name + "!";
    }
}
