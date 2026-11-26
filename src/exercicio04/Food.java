package exercicio04;

public record Food(double value) implements TaxCalculator {

    @Override
    public double calculateTax() {
        return value * 0.01;
    }
}
