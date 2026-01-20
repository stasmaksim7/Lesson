public class SortedStrings {
    private String[] array; // массив для хранения
    private int size;       // сколько элементов сейчас в массиве
    
    // Конструктор - создаем пустой массив на 10 элементов
    public SortedStrings() {
        array = new String[10];
        size = 0;
    }
    
    // Добавить строку в массив
    public void add(String str) {
        // Если массив полон - увеличиваем его в 2 раза
        if (size == array.length) {
            String[] newArray = new String[array.length * 2];
            // Копируем старые элементы в новый массив
            for (int i = 0; i < size; i++) {
                newArray[i] = array[i];
            }
            array = newArray;
        }
        
        // Находим место для вставки (чтобы длины шли по возрастанию)
        int position = 0;
        while (position < size && array[position].length() < str.length()) {
            position++;
        }
        
        // Сдвигаем все элементы вправо от позиции вставки
        for (int i = size; i > position; i--) {
            array[i] = array[i - 1];
        }
        
        // Вставляем новую строку
        array[position] = str;
        size++; // увеличиваем счетчик
    }
    
    // Вернуть самую длинную строку (последнюю в массиве)
    public String getMax() {
        if (size == 0) return null;
        return array[size - 1];
    }
    
    // Вернуть среднюю длину строк
    public double getAverageLength() {
        if (size == 0) return 0;
        
        int totalLength = 0;
        for (int i = 0; i < size; i++) {
            totalLength += array[i].length();
        }
        return (double) totalLength / size;
    }
    
    // Для тестирования - вывести массив
    public void printArray() {
        System.out.println("Массив строк:");
        for (int i = 0; i < size; i++) {
            System.out.println(i + ": '" + array[i] + "' (длина: " + array[i].length() + ")");
        }
    }
}