package br.com.rara.minhasmusicas.modelos;

public class Podcast extends Audio {
    private String apresentador;
    private String descricao;
    
    public String getApresentador() {
        return apresentador;
    }
    public void setApresentador(String apersentador) {
        this.apresentador = apersentador;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public int getClassificacao() {
        if(this.getTotalCurtidas() > 500){
            return 10;
        } else {
            return 5;
        }
        
    }

}
