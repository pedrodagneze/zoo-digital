package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Corredor;

public class Cachorro extends Mamifero implements Corredor {

    
    public Cachorro(String nome, int idade, String corPelo) {
        super(nome, idade, corPelo); 
    }

    public void emitirSom() {
        System.out.println(this.getNome() + " está latindo: Au Au!");
    }

    public void comer() {
        System.out.println(this.getNome() + " está roendo um osso.");
    }
    
    public void correr() {
        System.out.println(this.getNome() + " está correndo e farejando o chão.");
    }


}
