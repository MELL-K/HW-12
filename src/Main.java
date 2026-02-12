import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        System.out.println("Задание №1");
        checkIsLeapYear(2021);
        checkIsLeapYear(2024);

        System.out.println("Задание №2");
        defineAppVersion(0, 2020);
        defineAppVersion(1, 2026);

        System.out.println("Задание №3");
        printCardDeliveryDistance(90);
        printCardDeliveryDistance(190);
    }

    public static void checkIsLeapYear(int year) {
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
    }

    public static void defineAppVersion(int mobileOs, int movbileYear) {
        int currentYear = LocalDate.now().getYear();
        String mobileOsName = switch (mobileOs) {
            case 0 -> "iOs";
            case 1 -> "Android";
            default -> "неизвестная ОС";
        };
        if (movbileYear != currentYear) {
            System.out.println("Установите облегченную версию приложения для " + mobileOsName + "по ссылке");
        } else {
            System.out.println("Установите полную версию приложения для " + mobileOsName + "по ссылке");
        }
    }

    public static int calcCardDeliveryDistance(int distance) {
        if (distance <= 20) {
            return 1; // Доставка в пределах 20 км занимает сутки
        } else if (distance <= 60) {
            return 2; // Доставка в пределах от 20 км до 60 км занимает 2 дня
        } else if (distance <= 100) {
            return 3; // Доставка в пределах от 60 км до 100 км занимает 3 дня
        } else {
            return -1; // Свыше 100 км доставки нет
        }
    }

    public static void printCardDeliveryDistance(int distance) {
        int days = calcCardDeliveryDistance(distance);
        if (days > 0) {
            System.out.println("Потребуется дней: " + days);
        } else {
            System.out.println("Доставка не осуществляется");
        }
    }
}