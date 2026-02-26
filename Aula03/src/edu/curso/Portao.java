package edu.curso;
public class Portao{
    String altura;
    String largura;
    String cor;
    boolean automatico;
    boolean aberto;

    public void abrir(){
        if(!aberto){
            System.out.println("Abrindo o portão...");
            aberto = true;
        }else{
            System.out.println("O portão já está aberto.");
        }
    }

    public void acionarMotor(){
        aberto = true;
        System.out.println("Acionando o motor para abrir o portão...");
    }
    
    public void fechar(){
        if(aberto){
            System.out.println("Fechando o portão...");
            aberto = false;
        }else{
            System.out.println("O portão já está fechado.");
        }
    }
}
