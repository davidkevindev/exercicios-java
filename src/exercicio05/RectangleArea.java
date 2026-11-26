package exercicio05;

public record RectangleArea(double sideA, double sideB) implements GeometricCalculate {
    public double calculateArea(){
        return sideA * sideB;
    }
}
