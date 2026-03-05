import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите год в формате \"yyyy\"");
        int year = scanner.nextInt();
        int days;
        // чекаем год
        if (year % 400 == 0) {
            days = 366;
        } else if (year % 100 == 0) {
            days = 365;
            // делится на 100 но не на 400  невисокосный
        } else if (year % 4 == 0) {
            days = 366;
            // делится на 4 но не на 100  високосный
        } else {
            days = 365;
            // Все остальные случаи
        }

        System.out.println("Количество дней " + days);

        scanner.close();
    }
}