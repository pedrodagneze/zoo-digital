package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Nadador;

public class Golfinho extends Mamifero implements Nadador {

    public Golfinho(String nome, int idade, String corPelo) {
        super(nome, idade, corPelo); 
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " está emitindo estalidos e assobios.");
    }

    public void comer() {
        System.out.println(this.getNome() + " está comendo peixes pequenos.");
    }
    
    public void nadar() {
        System.out.println(this.getNome() + " está saltando e nadando com rapidez.");
    }

}
