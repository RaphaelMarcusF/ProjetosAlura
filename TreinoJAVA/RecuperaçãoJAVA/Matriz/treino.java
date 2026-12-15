public class treino {
    public static void main (String[]args)throws Exception{
    String[][] matriz = {
        {"João", "1000", "2000", "3000", "", ""},
        {"Maria", "4000", "5000", "6000", "", ""},
        {"Pedro", "1500", "1600", "1700", "", ""}};
    calculaMediaVendasVendedor(matriz);
    float media = calculaMediaTotal(matriz);
    variacao(media,matriz);
    imprimir(matriz);
    }

    private static void calculaMediaVendasVendedor(String[][] matriz){
        for(int linha = 0; linha < matriz.length; linha++){
            matriz[linha][4]=""+
                (Float.parseFloat(matriz[linha][1])+
                Float.parseFloat(matriz[linha][2])+
                Float.parseFloat(matriz[linha][3]))/3;
        }
    }

    private static float calculaMediaTotal(String[][] matriz){
        float soma = 0;
        for(int linha = 0; linha < matriz.length; linha++){
            soma += Float.parseFloat(matriz[linha][4]);
        }
        return soma/matriz.length;
    }

    private static void variacao (float media, String[][]matriz){
        float valor = 0;
        float resultado = 0;
        for(int linha = 0; linha < matriz.length; linha++){
            valor = Float.parseFloat(matriz[linha][4]);
            resultado = ((valor - media)/media)*100;
            matriz[linha][5] = ""+ resultado;
        }
    }
    private static void imprimir (String[][] matriz){
        System.out.println("Matriz de vendas");
        System.out.println("+----------+----------+----------+----------+----------+----------+----------+");
        System.out.println("| Nome\t| 1o.quatr.\t| 2o.quatr.\t| 3o.quatr.\t| Média\t| Variação |");
        System.out.println("+----------+----------+----------+----------+----------+----------+----------+");
        for(int linha = 0; linha < matriz.length; linha++){
            for(int coluna = 0; coluna < matriz[linha].length; coluna++){
                System.out.printf("| %-10s\t", matriz[linha][coluna]);
            }
            System.out.println("|");
            System.out.println("+----------+----------+----------+----------+----------+----------+----------+");
        }
    }

}
