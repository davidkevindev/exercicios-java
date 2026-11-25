package exercicio04;

public record Clothing(double value) implements TaxCalculator {

    @Override
    public double calculateTax(){
        return value * 0.025;
    }
}
