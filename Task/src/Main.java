public class Main {
    public static void main(String[] args) {
        // === 1. СОЗДАЁМ ТОВАРЫ (как на полках магазина) ===
        
        // Создаём ноутбук: название "Ноутбук", цена 75000
        Product laptop = new Product("Ноутбук", 75000.0);
        
        // Создаём мышку: название "Мышка", цена 1500
        Product mouse = new Product("Мышка", 1500.0);
        
        // Создаём клавиатуру: название "Клавиатура", цена 3000
        Product keyboard = new Product("Клавиатура", 3000.0);
        
        // === 2. СОЗДАЁМ КОРЗИНУ (берём тележку) ===
        Cart cart = new Cart();
        
        // === 3. КЛАДЁМ ТОВАРЫ В КОРЗИНУ ===
        cart.addProduct(laptop);
        cart.addProduct(mouse);
        cart.addProduct(keyboard);
        
        // === 4. ПОКАЗЫВАЕМ ЧТО В КОРЗИНЕ ===
        cart.printCart();
        
        // === 5. УДАЛЯЕМ ОДИН ТОВАР ===
        System.out.println("Удаляем: Мышка");
        cart.removeProduct("Мышка");
        
        // === 6. СНОВА ПОКАЗЫВАЕМ КОРЗИНУ ===
        cart.printCart();
        
        // === БОНУС: ПРОВЕРЯЕМ, ЧТО НЕЛЬЗЯ УДАЛИТЬ НЕСУЩЕСТВУЮЩИЙ ТОВАР ===
        cart.removeProduct("Монитор");  // Такого товара нет в корзине
    }
}