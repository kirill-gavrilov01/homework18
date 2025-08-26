package product;

// Товар со скидкой
class DiscountProduct extends Product {
    private int discountPercent;

    public DiscountProduct(String name, double price, int discountPercent) {
        super(name, price);
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateFinalPrice() { // Цена со скидкой
        return getPrice() * ((100 - discountPercent) / 100.0); // Применяем процент скидки
    }

    @Override
    public double getPrice() {
        return this.price;
    }
}