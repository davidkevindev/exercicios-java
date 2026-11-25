package exercicio04;

public record Clothing() implements TaxCalculator {

    @Override
    public double calculateTax(double value){
        return value * 0.025;
    }
}
