package org.example;

public class CalculadoraSimples {
    int a, b, numero;

    void soma() {
        System.out.println("Soma: " + (a + b));
    }

    void subtracao() {
        System.out.println("Subtracão: " + (a - b));
    }

    void multiplicacao() {
        System.out.println("Multiplicação: " + (a * b));
    }

    void divisao() {
        System.out.println("Divisão: " + (a / b));
    }

    void resto() {
        System.out.println("Resto da divisão:" + (a % b));
    }

    void attSoma() {
        numero += 3;
        System.out.println("Atribuição soma: " + numero);
    }

    void attSubtracao() {
        numero -= 2;
        System.out.println("Atribuição subtração: " + numero);
    }

    void attMultiplicacao() {
        numero *= 4;
        System.out.println("Atribuição multiplicação: " + numero);
    }

    void attDivisao() {
        numero /= 2;
        System.out.println("Atribuição divisao: " + numero);
    }
}
