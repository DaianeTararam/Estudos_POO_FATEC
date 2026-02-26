package edu.curso;

public class Furadeira {
    String marca;
    int potencia;
    String cor;
    int voltagem;
    boolean semFio;

    public void furar() {
        System.out.println("Furando com a furadeira " + marca);
    }
    public void ligar() {
        System.out.println("Ligando a furadeira " + marca);
    }
    public void desligar() {
        System.out.println("Desligando a furadeira " + marca);
    }
}
