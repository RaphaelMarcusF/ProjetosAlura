public class ex10 {
    public static void main(String[] args) {
        double consumoMedio = 12.5; // O carro faz 12,5 km por litro
        double capacidadeTanque = 50; // O tanque tem capacidade para 50 litros
        double combustivelAtual = 20; // Há 20 litros disponíveis
        double distanciaViagem = 2000; // A viagem planejada tem 200 km

        double autonomiaMaxima = consumoMedio*capacidadeTanque;
        double autonomiAtual = consumoMedio*combustivelAtual;

        System.out.println("Autonomia máxima do veículo: "+autonomiaMaxima+" km.");
        System.out.println("Autonomia atual: "+autonomiAtual+" km.");
        
        if(autonomiAtual >= distanciaViagem){
            System.out.println("Poderá concluir a viagem sem abastecer");
        }else{
            System.out.println("Terá que parar para abastecer");
        }

    }

}
