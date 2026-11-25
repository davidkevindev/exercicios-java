package exercicio04;

public record HealthAndWellBeing() implements TaxCalculator {

    @Override
    public double calculateTax(double value) {
        return value * 0.015;
    }
}
