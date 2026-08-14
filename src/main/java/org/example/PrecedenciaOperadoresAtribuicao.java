package org.example;

public class PrecedenciaOperadoresAtribuicao {
    int numero;
    int aux;

    void preInc() {
        aux = numero;
        System.out.println("Pre incremento: " + (++numero));
        numero = aux;
    }

    void posInc() {
        System.out.println("Pós incremento: " + (numero++));
        numero = aux;
    }

    void preDec() {
        System.out.println("Pré decremento: " + (--numero));
        numero = aux;
    }

    void posDec() {
        System.out.println("Pós decremento:" + (numero--));
        numero = aux;
    }
}
