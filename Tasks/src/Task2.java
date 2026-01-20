import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Вводим границы
        System.out.print("Введите начало отрезка a: ");
        double a = scanner.nextDouble();
        
        System.out.print("Введите конец отрезка b: ");
        double b = scanner.nextDouble();
        
        // Функция для вычисления значения интеграла в точке
        // F(x) = x⁴/4 + x²/2 + x
        double integralAtA = Math.pow(a, 4)/4 + Math.pow(a, 2)/2 + a;
        double integralAtB = Math.pow(b, 4)/4 + Math.pow(b, 2)/2 + b;
        
        // Площадь = F(b) - F(a)
        double area = integralAtB - integralAtA;
        
        System.out.printf("Площадь под графиком на отрезке [%.2f, %.2f]: %.4f\n", 
                         a, b, area);
        
        scanner.close();
    }
}