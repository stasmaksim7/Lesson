public class TestSortedStrings {
    public static void main(String[] args) {
        SortedStrings strings = new SortedStrings();
        
        // Добавляем строки в разном порядке
        strings.add("Привет");
        strings.add("Я");
        strings.add("учу");
        strings.add("Java");
        strings.add("быстро!");
        
        // Выводим массив
        strings.printArray();
        
        // Проверяем методы
        System.out.println("\nСамая длинная строка: '" + strings.getMax() + "'");
        System.out.println("Средняя длина: " + strings.getAverageLength());
        
        // Добавим еще
        strings.add("а");
        strings.add("оченьдлиннаястрока");
        
        System.out.println("\nПосле добавления:");
        strings.printArray();
        System.out.println("Самая длинная теперь: '" + strings.getMax() + "'");
        System.out.println("Средняя длина теперь: " + strings.getAverageLength());
    }
}