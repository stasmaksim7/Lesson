import java.util.ArrayList;  // Импортируем список (как тележка в супермаркете)

public class Cart {
    // тележка для товаров
    private ArrayList<Product> products;
    
    // Конструктор = берём пустую тележку
    public Cart() {
        products = new ArrayList<>();  // создаём пустой список
    }
    
    // положить товар в тележку
    public void addProduct(Product product) {
        products.add(product);  // просто добавляем товар в список
        System.out.println("Добавлен: " + product.getName());
    }
    
    // вытащить товар из тележки по названию
    public void removeProduct(String name) {
        // Проходим по всем товарам в тележке
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);  // берём товар под номером i
            
            // Если название совпадает с искомым
            if (product.getName().equals(name)) {
                products.remove(i);  // убираем товар из тележки
                System.out.println("Удалён: " + name);
                return;  // выходим из метода
            }
        }
        // Если товар не нашли
        System.out.println("Товар '" + name + "' не найден в корзине");
    }

    // посчитать сумму чека
    public double getTotal() {
        double total = 0.0;  // начинаем с нуля
        
        // Складываем цены всех товаров
        for (Product product : products) {
            total += product.getPrice();  // total = total + цена товара
        }
        
        return total;  // возвращаем итог
    }
    
    // показать содержимое тележки
    public void printCart() {
        System.out.println("\n=== Корзина ===");
        
        // Если тележка пустая
        if (products.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }
        
        // Показываем все товары с номерами
        for (int i = 0; i < products.size(); i++) {
            // i+1 потому что люди считают с 1, а компьютеры с 0
            System.out.println((i + 1) + ". " + products.get(i).toString());
        }
        
        // Показываем итоговую сумму
        System.out.println("Итого: " + getTotal() + " руб.\n");
    }
}