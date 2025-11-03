package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Predador;

public class Cobra extends Reptil implements Predador {

    public Cobra(String nome, int idade, String tipoPele) {
        super(nome, idade, tipoPele); 
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " está sibilando alto: Ssssss...");
    }

    public void comer() {
        System.out.println(this.getNome() + " está engolindo sua presa inteira.");
    }

    public void cacar() {
        System.out.println(this.getNome() + " está se rastejando silenciosamente para dar o bote.");
    }
}
