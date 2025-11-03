package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

public abstract class Mamifero extends Animal {

    private String corPelo; 

    public Mamifero(String nome, int idade, String corPelo) {
        
        super(nome, "Mamifero", idade); 
        this.corPelo = corPelo;
    }

    
    
    public String getCorPelo() {
        return corPelo;
    }

    public void setCorPelo(String corPelo) {
        this.corPelo = corPelo;
    }

    
    public void amamentar() {
        System.out.println(this.getNome() + " está amamentando seus filhotes.");
    }
    
   
}
