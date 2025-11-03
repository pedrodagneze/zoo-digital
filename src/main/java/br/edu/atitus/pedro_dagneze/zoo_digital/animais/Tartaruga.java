package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Corredor;

public class Tartaruga extends Reptil implements Corredor {

    public Tartaruga(String nome, int idade, String tipoPele) {
        super(nome, idade, tipoPele);
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " está bufando lentamente.");
    }

    public void comer() {
        System.out.println(this.getNome() + " está comendo vegetais.");
    }
    
    public void correr() {
        System.out.println(this.getNome() + " está se arrastando no chão com as patas (lento, mas se move!).");
    }
}
