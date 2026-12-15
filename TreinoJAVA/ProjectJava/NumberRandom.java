import java.util.Scanner;
import java.util.Random;

public class NumberRandom {
    public static void main(String[] args){
        Scanner ler = new Scanner(System.in);

        int numeroGerado = new Random().nextInt(100);
        int tentativa = 0;
        int numeroRecebido = 0;

        while(tentativa < 10){
            System.out.println("Qual foi o número gerado de 1 a 100? ");
            numeroRecebido = ler.nextInt();
            tentativa++;

            if(numeroRecebido == numeroGerado){
                System.out.println("Parabéns você acertou em "+tentativa+" tentativas");
                break;
                }else if (numeroRecebido < numeroGerado){
                    System.out.println("O número gerado é maior do que o seu");
                }else{
                    System.out.println("O número gerado é menor do que o seu");
                }
            }
        if(tentativa == 5 && numeroGerado != numeroRecebido){
            System.out.println("Você não acertou em 5 tentativas");
            System.out.println("O numero gerado foi "+ numeroGerado);
        }
    }
}
