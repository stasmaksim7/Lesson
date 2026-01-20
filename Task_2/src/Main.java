public class Main {
    public static void main(String[] args) {
        try {
            // Создаем фигуры (объекты)
            Rectangle rect = new Rectangle(5, 10);
            System.out.println("Прямоугольник:");
            System.out.println("Площадь: " + rect.getArea());
            System.out.println("Периметр: " + rect.getPerimeter());

            Circle circle = new Circle(7);
            System.out.println("\nКруг:");
            System.out.println("Площадь: " + circle.getArea());
            System.out.println("Периметр: " + circle.getPerimeter());

            Triangle triangle = new Triangle(3, 4, 5);
            System.out.println("\nТреугольник:");
            System.out.println("Площадь: " + triangle.getArea());
            System.out.println("Периметр: " + triangle.getPerimeter());

        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}