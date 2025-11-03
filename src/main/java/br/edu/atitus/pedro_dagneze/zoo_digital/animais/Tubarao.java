package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Predador;

public class Tubarao extends Peixe implements Nadador, Predador {

    
    public Tubarao(String nome, int idade, String tipoAgua) {
        super(nome, idade, tipoAgua); 
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " não emite sons complexos (apenas ruídos na água).");
    }

    public void comer() {
        System.out.println(this.getNome() + " está engolindo um peixe menor inteiro.");
    }
    
    public void nadar() {
        System.out.println(this.getNome() + " está nadando em alta velocidade, patrulhando o oceano.");
    }
    
    public void cacar() {
        System.out.println(this.getNome() + " está caçando uma foca ou peixe grande.");
    }
}
