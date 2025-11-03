package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Nadador;

public class Sardinha extends Peixe implements Nadador {

 
    public Sardinha(String nome, int idade, String tipoAgua) {
        super(nome, idade, tipoAgua); 
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " não emite sons complexos (apenas ruídos na água).");
    }

    public void comer() {
        System.out.println(this.getNome() + " está comendo plâncton.");
    }
    
    public void nadar() {
        System.out.println(this.getNome() + " está nadando em cardume.");
    }
}
