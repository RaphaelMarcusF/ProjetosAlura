import java.util.Scanner;
public class Finance {
    static Scanner ler = new Scanner(System.in);
    static String nome = "Raphael Marcus";
    static String tConta = "Corrente";
    static double iSaldo = 1500;
    static double aSaldo = 1500;

    public static void main(String[]args){
        int opcao;
        do{
            cabecalho();
            menu();

            opcao = Integer.parseInt(ler.nextLine());
                switch(opcao){
                    case 1:
                        consultarSaldo();
                        break;
                    case 2:
                        receberValor();
                        break;
                    case 3:
                        transferirValor();
                        break;
                    case 4:
                        sair();
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            }while (opcao != 4);
    }

    public static void cabecalho(){
        System.out.println("**************************************************");
        System.out.println("Nome: "+nome);
        System.out.println("Tipo de conta: "+tConta);
        System.out.println("Saldo inicial: "+iSaldo);
        System.out.println("**************************************************");
    }
    
    public static void menu(){
        System.out.println("O saldo atual é de R$"+aSaldo);
        System.out.println("1 - Consultar saldo");
        System.out.println("2 - Receber valores");
        System.out.println("3 - Transferir valores");
        System.out.println("4 - Sair");
        System.out.println("Digite o número da opção desejada: ");
    }

    public static void consultarSaldo(){
        System.out.println("R$"+aSaldo);
    }
    public static void receberValor(){
        System.out.println("Informe o valor a receber:");
        double valoRec = ler.nextDouble();
        aSaldo = valoRec + aSaldo;
        ler.nextLine();
        System.out.println("O saldo da conta atualizou para R$"+aSaldo);
    }
    public static void transferirValor(){
        System.out.println("Informe o valor que deseja retirar: ");
        double valorTrans = ler.nextDouble();
        ler.nextLine();
        if (aSaldo >= valorTrans){
            aSaldo = aSaldo - valorTrans;
            System.out.println("O saldo da conta atualizou para R$"+aSaldo);
        }else{
            System.out.println("Não há saldo suficiente..");
        }
    }
    public static void sair(){
        System.out.println("Fim do programa");
    }
}
