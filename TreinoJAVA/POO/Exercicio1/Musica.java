public class Musica {
    String titulo;
    String artista;
    int anoDeLancamento;
    double somaDasAvaliacoes;
    int numAvaliacoes;

    void fichaTecnica(){
        System.out.println("Título da música: "+titulo);
        System.out.println("Nome do artísta: "+artista);
        System.out.println("Ano de lançamento: "+anoDeLancamento);
    }

    void avaliar(double nota){
        somaDasAvaliacoes += nota;
        numAvaliacoes++;
    }

    double pegaMedia(){
        return somaDasAvaliacoes/numAvaliacoes;
    }
}
