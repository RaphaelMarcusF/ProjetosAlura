public class ConversorMoeda implements ConversaoFinanceira {
    @Override
    public void converterDolarParaReal(double valorDolar) {
        double cotacaoDolar = 4.80;
        double valorReal = valorDolar * cotacaoDolar;
        System.out.println("O valor em reais é: R$" + valorReal);
    }

    public double celsiusParaFahrenheit(double temperaturaCelsius) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'celsiusParaFahrenheit'");
    }
}