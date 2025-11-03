package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Corredor;

public class Lagartixa extends Reptil implements Corredor {

    public Lagartixa(String nome, int idade, String tipoPele) {
        super(nome, idade, tipoPele); 
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " está fazendo um som de 'Tsk-Tsk'.");
    }

    public void comer() {
        System.out.println(this.getNome() + " está caçando pequenos insetos.");
    }

    public void correr() {
        System.out.println(this.getNome() + " está correndo rapidamente pela parede.");
    }
}
