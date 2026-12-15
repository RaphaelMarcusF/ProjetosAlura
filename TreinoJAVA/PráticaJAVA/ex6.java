public class ex6 {
    public static void main(String[] args){
        String produto;
        double preco = 20;

        if (preco <= 50){
            produto = "Econômico";
        }else if (preco <= 200){
            produto = "Intermediário";
        }else if (preco > 200){
            produto = "Premium";
        }else{
            produto = "Inválido";
        }
        
        System.out.println("Categoria do produto escolhido é: "+produto);
    }
}
