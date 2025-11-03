package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Voador;


public class Pato extends Ave implements Nadador, Voador {

    public Pato(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    
    public void emitirSom() {
        System.out.println(getNome() + " está grasnando: Quack!");
    }

    
    public void comer() {
        System.out.println(getNome() + " está comendo insetos aquáticos.");
    }

    
    public void nadar() {
        System.out.println(getNome() + " está nadando com suas patas.");
    }

    
    public void voar() {
        System.out.println(getNome() + " está voando baixo.");
    }
}