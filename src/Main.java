import basket.ProductBasket;
import product.FixPriceProduct;
import product.Product;
import product.SimpleProduct;

public class Main {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();

        // Добавление разных типов товаров
        basket.add(new SimpleProduct("Хлеб", 50) {
            @Override
            public double calculateFinalPrice() {
                return 0;
            }

            @Override
            public double getPrice() {
                return 0;
            }
        });
        basket.add(new Product.DiscountProduct("Молоко", 100, 10) {
            @Override
            public double getPrice() {
                return 0;
            }
        });     // Молоко со скидкой 10%
        basket.add(new FixPriceProduct("Колбаса", 200));       // Колбаса с фиксированной ценой

        // Печать корзины
        basket.printBasket();
    }
}