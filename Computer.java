package bt03;

public class Computer {
    private double basePrice;
    private double tax;
    private double discount;

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
    public double calculatePrice(double basePrice) {
        return basePrice;
    }
    public double calculateTax(double basePrice, double tax) {
        return basePrice + tax;
    }
    public double calculateDiscount(double basePrice, double tax, double discount) {
        return basePrice + tax - discount;
    }
}
