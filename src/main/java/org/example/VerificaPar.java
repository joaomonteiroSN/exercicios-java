package org.example;

public class VerificaPar {
    int numero;

    void verificaPar() {
        String resultado = (numero % 2 == 0) ? "Número é par" : "Número é impar";

        System.out.println("O número é: " + resultado);
    }
}
