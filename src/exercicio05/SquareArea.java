package exercicio05;

public record SquareArea(double side) implements GeometricCalculate {
    public double calculateArea(){
        return side * side;
    }
}
