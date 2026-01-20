public class Rectangle {
    // Поля = характеристики (как переменные в классе)
    private double width;  // ширина
    private double height; // высота

    // Конструктор = создаем конкретный прямоугольник
    public Rectangle(double width, double height) {
        // Проверка: если ширина или высота <= 0 - ошибка
        if (width <= 0 || height <= 0) {
            throw new RuntimeException("There is no figure with such parameters.");
        }
        this.width = width;   // this = этот объект
        this.height = height;
    }

    // Метод = что умеет прямоугольник? Считать площадь
    public double getArea() {
        return width * height;
    }

    // Метод = считать периметр
    public double getPerimeter() {
        return 2 * (width + height);
    }
}