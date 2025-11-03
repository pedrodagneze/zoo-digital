package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Corredor;

public class Avestruz extends Ave implements Corredor {

  
    public Avestruz(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas); 
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " está bufando com a boca fechada.");
    }

    public void comer() {
        System.out.println(this.getNome() + " está comendo plantas e sementes.");
    }
    
    public void correr() {
        System.out.println(this.getNome() + " está correndo em alta velocidade pela savana.");
    }
    
}
