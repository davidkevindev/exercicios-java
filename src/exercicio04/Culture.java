package exercicio04;

public record Culture(double value) implements TaxCalculator {

    @Override
    public double calculateTax(){
        return value * 0.04;
    }
}
