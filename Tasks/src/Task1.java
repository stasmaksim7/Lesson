
public class Task1 {
    public static void main(String[] args) {
        int count = 0;  // Счетчик счастливых билетов
        
        // Перебираем все билеты от 000001 до 999999
        for (int ticket = 1; ticket <= 999999; ticket++) {
            // Превращаем число в строку с ведущими нулями
            String ticketStr = String.format("%06d", ticket);
            
            // Разбиваем на цифры
            int digit1 = ticketStr.charAt(0) - '0';  // Первая цифра
            int digit2 = ticketStr.charAt(1) - '0';  // Вторая
            int digit3 = ticketStr.charAt(2) - '0';  // Третья
            int digit4 = ticketStr.charAt(3) - '0';  // Четвертая
            int digit5 = ticketStr.charAt(4) - '0';  // Пятая
            int digit6 = ticketStr.charAt(5) - '0';  // Шестая
            
            // Суммы половинок
            int sumFirst = digit1 + digit2 + digit3;
            int sumLast = digit4 + digit5 + digit6;
            
            // Проверяем равенство
            if (sumFirst == sumLast) {
                count++;
            }
        }
        
        System.out.println("Количество счастливых билетов: " + count);
    }
}