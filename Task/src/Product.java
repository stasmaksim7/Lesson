// Класс = чертёж товара
public class Product {
    // Поля = характеристики товара
    private String name;   // название
    private double price;  // цена
    
    // Конструктор = создаём конкретный товар
    public Product(String name, double price) {
        this.name = name;    // "этого объекта name = переданному name"
        this.price = price;  // "этого объекта price = переданному price"
    }
    
    // Геттеры = способы посмотреть характеристики (не изменить!)
    
    // Геттер для названия
    public String getName() {
        return name;  // просто возвращаем название
    }
    
    // Геттер для цены
    public double getPrice() {
        return price;  // просто возвращаем цену
    }
    
    // Метод для красивого вывода
    @Override
    public String toString() {
        // Возвращаем строку в формате: "Ноутбук - 75000.0 руб."
        return name + " - " + price + " руб.";
    }
}