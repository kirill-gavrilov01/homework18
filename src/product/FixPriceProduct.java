package product;

// Фиксированная цена
public class FixPriceProduct extends Product {
    public FixPriceProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateFinalPrice() { // Цена фиксируется и остается неизменной
        return getPrice();
    }

    @Override
    public double getPrice() {
        return this.price;
    }
}