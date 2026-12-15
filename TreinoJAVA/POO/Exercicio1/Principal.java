public class Principal {

    public static void main(String[] args) {
    //Pessoa
        Pessoa pessoa = new Pessoa();
        pessoa.saudacao();

    //Calculadora
        Calculadora calculadora = new Calculadora();
        double resultado = calculadora.dobra(5);
        System.out.println(resultado);

    //Música
        Musica favoritMusica = new Musica();

        favoritMusica.titulo = "Sunflower";
        favoritMusica.artista = "Post Malone";
        favoritMusica.anoDeLancamento = 2018;

        favoritMusica.fichaTecnica();

        favoritMusica.avaliar(9.5);
        favoritMusica.avaliar(10);
        favoritMusica.avaliar(8.5);

        double mediaAvaliacoes = favoritMusica.pegaMedia();
        System.out.println("Média das avaliações: "+mediaAvaliacoes);

    //Carro
    Carro meuCarro = new Carro();
        meuCarro.modelo = "Gol";
        meuCarro.ano = 2023;
        meuCarro.cor = "Preto";

        meuCarro.exibeFichaTecnica();


        System.out.println("Idade do carro: " + meuCarro.calculaIdade() + " anos");
    
    //Aluno
        //Crie uma classe Aluno com atributos nome, idade, e um método para exibir informações. Crie uma instância da classe Aluno, atribua valores aos seus atributos e utilize o método para exibir as informações.
    Aluno meuAluno = new Aluno();
        meuAluno.nome = "Raphael";
        meuAluno.idade = 20;

        meuAluno.exibeInformacoes();
    }
}
