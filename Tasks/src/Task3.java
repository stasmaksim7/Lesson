import java.util.Scanner;

public class Task3 {
    
    // Функция, корень которой ищем
    static double f(double x) {
        return Math.pow(x, 3) + x + 1;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Поиск корня функции f(x) = x**3 + x + 1");
        
        // Начальные границы (знаем, что f(-1) < 0, f(0) > 0)
        double left = -1.0;
        double right = 0.0;
        double precision = 0.000001;  // Точность
        double root = 0;
        
        // Метод половинного деления
        while (right - left > precision) {
            root = (left + right) / 2;  // Середина
            
            if (f(root) == 0) {
                break;  // Нашли точный корень
            } else if (f(left) * f(root) < 0) {
                // Корень слева
                right = root;
            } else {
                // Корень справа
                left = root;
            }
        }
        
        System.out.printf("Корень функции: x = %.6f\n", root);
        System.out.printf("Проверка: f(%.6f) = %.6f\n", root, f(root));
        
        scanner.close();
    }
}