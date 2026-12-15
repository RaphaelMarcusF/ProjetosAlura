public class ex7{
    public static void main(String[]args){
        int numero = 849;
        String parImpar;

        if (numero%2 == 0){
            parImpar = "Par";
        }else {
            parImpar = "Impar";
        }
        System.out.println("O número "+numero+" é "+parImpar+".");
    }
}