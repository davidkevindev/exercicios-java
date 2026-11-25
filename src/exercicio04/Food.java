package exercicio04;

public record Food() implements TaxCalculator {

    @Override
    public double calculateTax(double value) {
        return value * 0.01;
    }
}
