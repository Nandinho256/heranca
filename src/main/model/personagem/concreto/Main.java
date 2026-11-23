package main.model.personagem.concreto;
import main.model.personagem.concreto.Guerreira;
public class Main {
    public static void main(String[] args) {
        Guerreira n1 = new Guerreira("Aurora");
        n1.receberDano(20);
        if(n1.defender()){
            System.out.println("Defendendo....");
        }else {
            System.out.println("Sem Defesa ");
        }
        System.out.println(n1.getNome() + "tem"+ n1.getVida()+ "pontos de vida!");
    }
}
