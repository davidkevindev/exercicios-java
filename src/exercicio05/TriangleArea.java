package exercicio05;

public record TriangleArea(double height, double base) implements GeometricCalculate {
    public double calculateArea(){
        return (height * base) / 2;
    }
}
