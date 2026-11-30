package main.model.personagem.concreto;

import main.model.personagem.Personagem;

public class Arqueiro extends Personagem {
    private int numFlechas;

    public Arqueiro (String nome){
        super(nome);
        this.numFlechas = 30;

    }

   @Override
    public void atacar() {
        System.out.println(getNome() + " Dispara!");
    }
}
