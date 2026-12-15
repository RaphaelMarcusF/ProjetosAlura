public class final {
    public static void main (String[]args)throws Exception{
    String[][] matriz = {
        {"uguinho", "1000", "2000", "3000", "", ""},
        {"luizinho", "4000", "5000", "6000", "", ""},
        {"zezinho", "1500", "1600", "1700", "", ""}};
    calculaMediaVendasVendedor(matriz);
    float media = calculaMediaTotal(matriz);
    variacao(media,matriz);
    imprimir(matriz);
    }

    private static float calculaMediaTotal (String[][]matriz){
        float soma = 0;
        for(int linha = 0; linha < matriz.length;linha++){
            soma += Float.parseFloat(matriz[linha][4]);
        }
    }
}