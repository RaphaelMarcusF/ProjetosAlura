import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class tests {
    static ArrayList<String> texto = new ArrayList<>();
    static Scanner ler = new Scanner(System.in);

    static String arquivo = "";
    static boolean alterado = false;
    
    public static void main (String[]args){
        int opcao;
        do{
            mostrarTexto();
            menu();

            opcao = Integer.parseInt(ler.nextLine());
        
            switch(opcao){
                case 1:
                    inserir();
                    break;

                case 2:
                    editar();
                    break;

                case 3:
                    remover();
                    break;

                case 4:
                    abrir();
                    break;
                
                case 5:
                    salvar();
                    break;

                case 6:
                    sair();
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }while (opcao != 6);
    }
    public static void menu(){
        System.out.println("1 - Inserir");
        System.out.println("2 - Editar");
        System.out.println("3 - Remover");
        System.out.println("4 - Abrir");
        System.out.println("5 - Salvar");
        System.out.println("6 - Sair");
    }

    public static void mostrarTexto(){
        System.out.println("---TEXTO---");
        for(int i = 0; i < texto.size();i++){
            System.out.println((i+1)+"-"+ texto.get(i));
        }

        if (texto.isEmpty()){
            System.out.println("(vazio)");
        }

        System.out.println();
    }
    
    public static void inserir(){
        System.out.println("Digite alinha: ");
        texto.add(ler.nextLine());
        alterado = true;
    }

    public static void editar(){
        System.out.println("Qual linha vai editar? ");
        int linha = Integer.parseInt(ler.nextLine());
        System.out.println("Qual será o novo texto? ");
        texto.set(linha - 1, ler.nextLine());
        alterado = true;
    }

    public static void remover(){
        System.out.println("Qual linha irá remover? ");
        int linha = Integer.parseInt(ler.nextLine());
        texto.remove(linha - 1);
        alterado = true;
    }

    public static void abrir(){
        System.out.println("Nome do arquivo: ");
        arquivo = ler.nextLine();

        try{
            BufferedReader  br = new BufferedReader(new FileReader(arquivo));
            texto.clear();
            String linha;

            while((linha = br.readLine()) != null){
                texto.add(linha);
            }

            br.close();
            alterado = false;

            System.out.println("Aquivo aberto!");
        }catch (Exception erro){
            System.out.println("Erro ao abrir arquivo");
        }
    }
    public static void salvar(){
        try{
            if(arquivo.equals("")){
                System.out.println("Nome do arquivo: ");
                arquivo = ler.nextLine();
            }
            BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo));
            for(String linha : texto){
                bw.write(linha);
                bw.newLine();
            }   
            bw.close();
            alterado = false;
            
            System.out.println("Aquivo salvo!");
        }catch (Exception erro){
            System.out.println("Erro ao salvar");
        }
    }
    
    public static void sair(){
        if (alterado){
            System.out.println("Salvar antes de sair?(s/n): ");
            if(ler.nextLine().equalsIgnoreCase("s")){
                salvar();
            }
        }
        System.out.println("Fim do programa");
        }
    }    

