package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testWithName() {
        assertEquals("Hello, Amit!", App.sayHello("Amit"));
    }

    @Test
    void testWithoutName() {
        assertEquals("Hello, World!", App.sayHello(""));
    }
}
