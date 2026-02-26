package edu.curso;

public class Medicamento {
    String nome;
    String fabricante;
    String principioAtivo;
    String dosagem;
    String formaFarmaceutica;

    public void administrar() {
        System.out.println("Administrando o medicamento " + nome);
    }

    public void armazenar() {
        System.out.println("Armazenando o medicamento " + nome);
    }

    public void descartar() {
        System.out.println("Descartando o medicamento do fabricante " + fabricante);
    }

}
