package com.practica;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    Calculadora calc = new Calculadora();

    @Test
    void testSumar() {
        assertEquals(15, calc.sumar(10, 5));
    }

    @Test
    void testRestar() {
        assertEquals(5, calc.restar(10, 5));
    }

    @Test
    void testMultiplicar() {
        assertEquals(50, calc.multiplicar(10, 5));
    }

    @Test
    void testDividir() {
        assertEquals(2.0, calc.dividir(10, 5));
    }

    @Test
    void testDividirEntreCero() {
        assertThrows(ArithmeticException.class, () -> calc.dividir(10, 0));
    }
}
