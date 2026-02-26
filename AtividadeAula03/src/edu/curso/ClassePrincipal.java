package edu.curso;

public class ClassePrincipal {
    public static void main(String[] args) {
        Caixa caixa = new Caixa();
        caixa.venda(100.0);
        caixa.venda(50.0, 25.0, 75.0);
    }
}
