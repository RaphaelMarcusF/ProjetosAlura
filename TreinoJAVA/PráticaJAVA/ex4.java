public class ex4 {
    //transforma celsius em fahrenheit
    public static void main(String[] args){
        double celsius = 20;
        double fahrenheit = (celsius*1.8)+32;

        String mensagem = String.format("%f celsius em fahrenheit são %f",celsius,fahrenheit);
        System.out.println(mensagem);

        int fahrenheitInteira = (int) (fahrenheit);
        System.out.println("Esse é a temperatura em fahrenheit: "+fahrenheitInteira);
    }
    
}
