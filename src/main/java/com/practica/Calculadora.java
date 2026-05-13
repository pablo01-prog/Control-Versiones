package com.practica;

/**
 * Clase Calculadora - Proyecto para practicar control de versiones en IntelliJ
 * Operaciones: Clone → Commit → Push → Pull
 */
public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public double dividir(int a, int b) {
        if (b == 0) throw new ArithmeticException("No se puede dividir entre cero");
        return (double) a / b;
    }

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        System.out.println("=== Calculadora v1.0 ===");
        System.out.println("Suma:           " + calc.sumar(10, 5));
        System.out.println("Resta:          " + calc.restar(10, 5));
        System.out.println("Multiplicación: " + calc.multiplicar(10, 5));
        System.out.println("División:       " + calc.dividir(10, 5));

        public String Saludar(){
            return "Saludar";
        }

        public String Despedirse(){
            return "Adios";
        }

        public String Aprobar(){
            return "He aprobado el examen con un 10";
        }

    }


}
