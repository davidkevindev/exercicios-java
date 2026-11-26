package exercicio05;

public record CircleArea(double r) implements GeometricCalculate {
    private static final double p = 3.14;
    public double calculateArea(){
        return (r * r) * p;
    }
}
