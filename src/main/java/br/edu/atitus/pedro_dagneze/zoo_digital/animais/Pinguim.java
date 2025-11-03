package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Nadador;


public class Pinguim extends Ave implements Nadador {

    public Pinguim(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    
    public void emitirSom() {
        System.out.println(getNome() + " está gritando: Aak!.");
    }

    
    public void comer() {
        System.out.println(getNome() + " está comendo peixes.");
    }

    
    public void nadar() {
        System.out.println(getNome() + " está nadando com suas asas.");
    }
}