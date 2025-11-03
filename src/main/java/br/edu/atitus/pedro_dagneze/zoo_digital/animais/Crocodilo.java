package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Predador;

public class Crocodilo extends Reptil implements Nadador, Predador {

    public Crocodilo(String nome, int idade, String tipoPele) {
        super(nome, idade, tipoPele); 
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " está sibilando e rugindo baixo: Hsssss...");
    }

    public void comer() {
        System.out.println(this.getNome() + " está mordendo e girando a presa.");
    }
    
    public void nadar() {
        System.out.println(this.getNome() + " está nadando lentamente com os olhos acima da água.");
    }

    public void cacar() {
        System.out.println(this.getNome() + " está emboscando um animal na beira do rio.");
    }
}
