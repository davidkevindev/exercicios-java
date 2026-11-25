package exercicio05;

public record circleArea(double r) implements geometricCalculate{
    private static final double p = 3.14;
    public double calculateArea(){
        return r * p;
    }
}
