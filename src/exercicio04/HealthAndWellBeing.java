package exercicio04;

public record HealthAndWellBeing(double value) implements TaxCalculator {

    @Override
    public double calculateTax() {
        return value * 0.015;
    }
}
