package edu.curso;
public class ClassePrincipal {
    public static void main(String[] args) {
        Furadeira f1 = new Furadeira();
        Furadeira f2 = new Furadeira();

        Portao p1 = new Portao();
        Portao p2 = new Portao();

        Medicamento m1 = new Medicamento();
        Medicamento m2 = new Medicamento();  

        f1.marca = "Bosch";
        f2.marca = "Makita";

        p1.altura = "2 metros";    
        p2.automatico = false;

        m1.nome = "Paracetamol";
        m2.nome = "Ibuprofeno";

        f1.ligar();
        f2.furar();

        p1.abrir();
        p2.fechar();

        m1.administrar();
        m2.armazenar();
    }
}
