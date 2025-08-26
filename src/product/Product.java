package product;

// Общий интерфейс или абстрактный класс для всех продуктов
public abstract class Product {
    protected String isSpecial; // признак специального товара
    protected double basePrice;  // исходная цена товара
    protected double price;

    public Product(String isSpecial, double basePrice) {
        this.isSpecial = isSpecial;
        this.basePrice = basePrice;
    }


    // Определение, является ли товар специальным
    public boolean isSpecial() {
        return Boolean.parseBoolean(isSpecial);
    }

    // Абстрактный метод для расчета итоговой цены продукта
    public abstract double calculateFinalPrice();

    // Переопределяемый метод toString()
    @Override
    public String toString() {
        return "Цена: " + calculateFinalPrice() + ", Специальный: " + isSpecial;
    }

    public abstract double getPrice();

    public static abstract class DiscountProduct extends Product {
        private double discountPercent; // Процент скидки

        public DiscountProduct(String isSpecial, double basePrice, double discountPercent) {
            super(isSpecial, basePrice);
            this.discountPercent = discountPercent;
        }

        public DiscountProduct(String isSpecial, double basePrice) {
            super(isSpecial, basePrice);
        }

        @Override
        public double calculateFinalPrice() {
            return basePrice * (1 - discountPercent / 100); // Итоговая цена с учётом скидки
        }
    }

    // Класс обычного товара с фиксированной ценой
    static abstract class FixPriceProduct extends Product {
        public FixPriceProduct(String isSpecial, double basePrice) {
            super(isSpecial, basePrice);
        }

        @Override
        public double calculateFinalPrice() {
            return basePrice; // Просто возвращаем фиксированную цену
        }
    }
}



