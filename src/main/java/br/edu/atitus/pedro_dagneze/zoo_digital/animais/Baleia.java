package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Nadador;

public class Baleia extends Mamifero implements Nadador {

    public Baleia(String nome, int idade, String corPelo) {
        super(nome, idade, corPelo);
    }

    @Override
    public void emitirSom() {
        System.out.println(this.getNome() + " está cantando um som profundo.");
    }

    @Override
    public void comer() {
        System.out.println(this.getNome() + " está filtrando krill.");
    }

    @Override
    public void nadar() {
        System.out.println(this.getNome() + " está nadando nas profundezas do oceano.");
    }
}
