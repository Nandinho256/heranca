package main.model.personagem.concreto;

import main.model.personagem.Personagem;

public class Guerreira extends Personagem {

 private int escudo;

 public Guerreira (String nome){
     super(nome);
     this.escudo = 3;
 }
 public boolean defender(){
     if (this.escudo > 0){
         this.escudo--;
         System.out.println(nome + " Defende!");
         return true;
     }
     System.out.println(nome + " Não tem escudo");
     return false;
 }
}
