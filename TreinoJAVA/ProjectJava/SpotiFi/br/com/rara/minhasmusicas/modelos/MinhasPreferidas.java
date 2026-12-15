package br.com.rara.minhasmusicas.modelos;

public class MinhasPreferidas {
    public void inclui(Audio audio){
        if(audio.getClassificacao() >= 8){
            System.out.println(audio.getTitulo() + " é considerado sucesso absoluto e preferido do público!"); 
        }else{
            System.out.println(audio.getTitulo() + " também é um dos que todo mundo está curtindo!");
        }
    }
}
