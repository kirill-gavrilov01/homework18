package product;

public class SimpleProduct extends Product {
    public SimpleProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateFinalPrice() { // Итоговая цена равна обычной цене
        return getPrice();
    }

    @Override
    public double getPrice() {
        return this.price;
    }
}