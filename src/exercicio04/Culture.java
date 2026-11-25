package exercicio04;

public record Culture() implements TaxCalculator {

    @Override
    public double calculateTax(double value){
        return value * 0.04;
    }
}
