package com.example.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.api.Calculator;
import com.example.api.Greeter;
import org.junit.jupiter.api.Test;

class ImplTest {

    @Test
    void greeterGreetsByName() {
        Greeter greeter = new DefaultGreeter();
        assertEquals("Hello, Alice!", greeter.greet("Alice"));
    }

    @Test
    void calculatorAddsAndSubtracts() {
        Calculator calculator = new SimpleCalculator();
        assertEquals(5, calculator.add(2, 3));
        assertEquals(-1, calculator.subtract(2, 3));
    }
}
