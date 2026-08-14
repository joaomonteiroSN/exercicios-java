package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {
      int farinha = 2;
      System.out.println("A receita requer " + farinha + " xícaras de farinha");

      //Exercício Padaria
      ControleEstoquePadaria estoque = new ControleEstoquePadaria();
      estoque.quantidadeFarinha = 10;
      estoque.quantidadeAcucar = 20;

      estoque.estoque();

      //Exercício Area do retangulo
      CalculadoraAreaRetangulo calculadora = new CalculadoraAreaRetangulo();
      calculadora.altura = 5.0;
      calculadora.largura = 6.7;

      calculadora.calcularArea();

      //Exercicio Calculadora Simples
      CalculadoraSimples calculadoraSimples = new CalculadoraSimples();

      calculadoraSimples.a = 10;
      calculadoraSimples.b = 2;
      calculadoraSimples.numero = 100;

      calculadoraSimples.soma();
      calculadoraSimples.subtracao();
      calculadoraSimples.multiplicacao();
      calculadoraSimples.divisao();
      calculadoraSimples.resto();
      calculadoraSimples.attSoma();
      calculadoraSimples.attSubtracao();
      calculadoraSimples.attMultiplicacao();
      calculadoraSimples.attDivisao();

      //Exercício Precedencia de operadores

      PrecedenciaOperadoresAtribuicao precedenciaOp = new PrecedenciaOperadoresAtribuicao();
      precedenciaOp.numero = 10;

      precedenciaOp.preInc();
      precedenciaOp.posInc();
      precedenciaOp.preDec();
      precedenciaOp.posDec();

      //Exercício par ou impar
      VerificaPar valor = new VerificaPar();
      valor.numero = 105;

      valor.verificaPar();
  }
}