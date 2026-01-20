public class Triangle {
    private double a, b, c; // три стороны
    
    public Triangle(double a, double b, double c) {
        // Проверка: треугольник существует если каждая сторона меньше суммы двух других
        if (a <= 0 || b <= 0 || c <= 0 || 
            a + b <= c || a + c <= b || b + c <= a) {
            throw new RuntimeException("There is no figure with such parameters.");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }
    
    public double getArea() {
        // Формула Герона: √(p(p-a)(p-b)(p-c))
        double p = (a + b + c) / 2; // полупериметр
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
    
    public double getPerimeter() {
        return a + b + c;
    }
}