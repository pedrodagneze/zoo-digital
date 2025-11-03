package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Predador;
import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Voador;

public class Gaviao extends Ave implements Predador, Voador {

    
    public Gaviao(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas); 
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " está gritando: Kreee-ah!");
    }

    public void comer() {
        System.out.println(this.getNome() + " está dilacerando sua presa com o bico.");
    }
    
    public void cacar() {
        System.out.println(this.getNome() + " está planando, procurando por roedores no chão.");
    }

    public void voar() {
        System.out.println(this.getNome() + " está voando alto, patrulhando o território.");
    }
    

}
