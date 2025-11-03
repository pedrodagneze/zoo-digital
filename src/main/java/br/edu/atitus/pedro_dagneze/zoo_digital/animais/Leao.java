package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Predador;

public class Leao extends Mamifero implements Corredor, Predador {

    public Leao(String nome, int idade, String corPelo) {
        super(nome, idade, corPelo);
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " está rugindo: RROOAARR!");
    }

    public void comer() {
        System.out.println(this.getNome() + " está devorando uma presa.");
    }

    public void cacar() {
        System.out.println(this.getNome() + " está espreitando sua caça na savana.");
    }
    
    public void correr() {
        System.out.println(this.getNome() + " está correndo em alta velocidade.");
    }
}
