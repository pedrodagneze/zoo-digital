package br.edu.atitus.pedro_dagneze.zoo_digital.animais;

public abstract class Reptil extends Animal {

    private String tipoPele; 

    public Reptil(String nome, int idade, String tipoPele) {
        
        super(nome, "Reptil", idade); 
        this.tipoPele = tipoPele;
    }
    public String getTipoPele() {

    	return tipoPele;

    	}



    	public void setTipoPele(String tipoPele) {

    	this.tipoPele = tipoPele;

    	}




    	public void trocarPele() {

    	System.out.println(this.getNome() + " está trocando de pele.");

    	}
		public void rastejar() {
			// TODO Auto-generated method stub
			
		}



    	}