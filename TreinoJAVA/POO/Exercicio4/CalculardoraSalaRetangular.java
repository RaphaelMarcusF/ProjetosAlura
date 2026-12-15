public class CalculardoraSalaRetangular implements CalculadoraGeometrica {
    @Override
    public void calcularArea(double altura, double largura){
        double area = altura * largura;
        System.out.println("A área da sala é de "+ area);
    }

    @Override
    public void calcularPerimetro(double altura, double largura){
        double perimetro = 2*(altura + largura);
        System.out.println("O perímetro da sala retangular é de "+ perimetro);
    }

}
