import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {

        // Criando o ArrayList de Pessoa
        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();

        // Criando três pessoas
        Pessoa pessoa1 = new Pessoa("Akemi", 18);
        Pessoa pessoa2 = new Pessoa("Rodrigo", 30);
        Pessoa pessoa3 = new Pessoa("Caroline", 35);

        // Adicionando as pessoas à lista
        listaDePessoas.add(pessoa1);
        listaDePessoas.add(pessoa2);
        listaDePessoas.add(pessoa3);

        // Imprimindo o tamanho da lista
        System.out.println("Tamanho da lista: " + listaDePessoas.size());

        // Imprimindo a primeira pessoa
        System.out.println("Primeira Pessoa: " + listaDePessoas.get(0));

        // Imprimindo a lista completa
        System.out.println("Lista de Pessoas:");

        for (Pessoa pessoa : listaDePessoas) {
            System.out.println(pessoa);
        }
    }
}