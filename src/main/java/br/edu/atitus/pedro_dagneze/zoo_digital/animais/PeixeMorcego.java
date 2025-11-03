package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.pedro_dagneze.zoo_digital.comportamentos.Voador;


public class PeixeMorcego extends Peixe implements Nadador, Voador {

    
    public PeixeMorcego(String nome, int idade) {
        super(nome, idade, "Salgada"); 
    }

    
    public void emitirSom() {
        System.out.println(getNome() + " não emite som audível.");
    }

    
    public void comer() {
        System.out.println(getNome() + " está comendo crustáceos.");
    }

   
    public void nadar() {
        System.out.println(getNome() + " está nadando lentamente.");
    }
    
    
    public void voar() {
        System.out.println(getNome() + " está planando sobre a água.");
    }
}