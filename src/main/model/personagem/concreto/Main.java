package main.model.personagem.concreto;
import java.util.ArrayList;
import main.model.personagem.Personagem;

public class Main {

    public static void main(String[] args) {
        ArrayList<Personagem> party = new ArrayList();
        party.add(new Guerreira("Vede"));
        party.add(new Arqueiro( "Billy"));
        party.add(new Curandeira( "Emilly"));

        for(Personagem a : party){
            a.atacar();
        }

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
