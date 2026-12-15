package br.com.rara.screenmatch.principal;

import java.util.ArrayList;

import br.com.rara.screenmatch.modelos.Filme;
import br.com.rara.screenmatch.modelos.Serie;
import br.com.rara.screenmatch.modelos.Titulo;

public class PrincipalComListas {
    public static void main(String[] args) {
        Filme meuFilme = new Filme("O poderoso chefão", 1970);
        Filme outroFilme = new Filme("Avatar", 2023);
        Filme filmeDoPaulo = new Filme("Dogville", 2003);
        Serie lost = new Serie("Lost", 2004);

        Filme f1 = filmeDoPaulo;

        ArrayList<Titulo> lista = new ArrayList<>();
        lista.add(filmeDoPaulo);
        lista.add(meuFilme);
        lista.add(outroFilme);
        lista.add(lost);

        for (Titulo item: lista){
        System.out.println(item.getNome());
        if(item instanceof Filme filme && filme.getClassificacao() > 2){
            System.out.println("Classificação" + filme.getClassificacao());
            }
        
        }
    }
}
