package edu.curso;

public class Caixa {
    double saldo;

    public void venda(double valorProduto){
        saldo += valorProduto;
        System.out.println("Venda realizada. Saldo atual: " + saldo);
    }

    public void venda(double... produtos){
        for(double produto : produtos){
            saldo+=produto;
        }
        System.out.println("Venda realizada. Saldo atual: " + saldo);
    }
}
