public class Principal {
    public static void main(String[]args){
    System.out.println("Conta Bancária");
        ContaBanco conta = new ContaBanco();

        conta.setNumeroConta(123);
        conta.setSaldo(1000);
        conta.titular = "Raphael";

        System.out.println("Número da conta: "+ conta.getNumeroConta());
        System.out.println("Saldo: "+ conta.getSaldo());
        System.out.println("Títular: "+ conta.titular);

        conta.setSaldo(1500);
        System.out.println("Novo saldo: "+ conta.getSaldo());

    System.out.println("Idade da pessoa");

        IdadePerson pessoa1 = new IdadePerson();

        pessoa1.setNome("Raphael");
        pessoa1.setIdade(20);

        IdadePerson pessoa2 = new IdadePerson();

        pessoa2.setNome("Manuela");
        pessoa2.setIdade(16);

        System.out.println(pessoa1.getNome() + " tem " + pessoa1.getIdade() + " anos ");
        pessoa1.verificaIdade();

        System.out.println(pessoa2.getNome() + " tem " + pessoa2.getIdade() + " anos ");
        pessoa2.verificaIdade();

    System.out.println("Produto desconto");

        Produto produto = new Produto("Mesa", 300);

        System.out.println("Nome do produto: "+ produto.getNome());
        System.out.println("Preço do produto: "+ produto.getPreco());

        produto.aplicarDesconto(10);
        System.out.println("Novo preço com o desconto: "+ produto.getPreco());

    System.out.println("Média do Aluno");
        
        Aluno aluno = new Aluno("Gerosvaldo", 8, 9, 7.5);

        System.out.println("Nome: "+ aluno.getNome());
        System.out.println("Primeira nota: "+ aluno.getNota1());
        System.out.println("Segunda nota: "+ aluno.getNota2());
        System.out.println("Terceira nota: "+ aluno.getNota3());

        System.out.println("Média Aluno: "+ aluno.calcularMedia());

    System.out.println("Livro info");

        Livro livro = new Livro();
        livro.setTitulo("Cristianismo puro e simples");
        livro.setAutor("C.S. Lewis");
        
        livro.exibirDetalhes();
    }
}
