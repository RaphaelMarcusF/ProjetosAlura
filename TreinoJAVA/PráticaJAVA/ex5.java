public class ex5{
    public static void main(String[]args){

        String titulo = "Principe";
        String autor = "Maquiavel";
        int nPag = 74;
        double preco = 18.49;
        char categoria = 'H';
        String descricaoCategoria;

        if (categoria == 'F'){
            descricaoCategoria = "Ficção";
        }else if (categoria == 'N'){
            descricaoCategoria = "Não Ficção";
        }else if (categoria == 'H'){
            descricaoCategoria = "História";
        }else if (categoria =='T'){
            descricaoCategoria = "Tecnologia";
        }else{
            descricaoCategoria = "Categoria inválida ou não encontrada!";
        }

    System.out.println("Livro cadastrado: "+titulo+", de "+autor+". Ele possui "+nPag+" páginas, custa R$"+preco+" e pertence à categoria "+descricaoCategoria+".");
    
    }
    
}
