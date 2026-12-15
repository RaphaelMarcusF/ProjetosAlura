public class Testes {
    public static void main(String[] args) {
        ConversorMoeda conversor = new ConversorMoeda();
        conversor.converterDolarParaReal(50); // Exemplo com o valor em dólar


        CalculardoraSalaRetangular calculadora = new CalculardoraSalaRetangular();
        calculadora.calcularArea(5,8);
        calculadora.calcularPerimetro(5, 8);


        TabuadaMultiplicacao tabuada = new TabuadaMultiplicacao();
        tabuada.mostrarTabuada(2);


       ConversorTemperatura temperatura = new ConversorTemperaturaPadrao();
        double temperaturaCelsius = 25;
        double temperaturaFahrenheit = temperatura.celsiusParaFahrenheit(temperaturaCelsius);
        System.out.println(temperaturaCelsius + " Celsius é igual a " + temperaturaFahrenheit + " Fahrenheit.");
        temperaturaFahrenheit = 77;
        temperaturaCelsius = temperatura.fahrenheitParaCelsius(temperaturaFahrenheit);
        System.out.println(temperaturaFahrenheit + " Fahrenheit é igual a " + temperaturaCelsius + " Celsius.");
    
    
        
    }
}