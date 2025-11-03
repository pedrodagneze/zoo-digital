package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Nadador;


public class Traira extends Peixe implements Nadador {

    
    public Traira(String nome, int idade) {
        super(nome, idade, "Doce"); 
    }

    
    public void emitirSom() {
        System.out.println(getNome() + " está fazendo barulho na água.");
    }

    
    public void comer() {
        System.out.println(getNome() + " está caçando e comendo peixes menores.");
    }

    
    public void nadar() {
        System.out.println(getNome() + " está nadando rapidamente entre as plantas aquáticas.");
    }
}