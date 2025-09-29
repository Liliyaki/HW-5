//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        char clientOS = '0';
        switch (clientOS) {
            case '0':
                System.out.println("Установите версию приложения для iOS по ссылке.");
                break;
            case '1':
                System.out.println("Установите версию приложения для Android по ссылке.");
                break;

        }
        System.out.println("Задача 2");
        int clientDeviceYear = 2014;
        int clientOS2 = 0;
        String message;
        if (clientDeviceYear < 2015) {
            message = "Установите облегченную версию приложения для ";
        } else {
            message = "Установите версию приложения для ";
        }
        if (clientOS2 == 0) {
            message += "iOS по ссылке.";
        } else {
            message += "Android по ссылке.";
        }
        System.out.println(message);
        System.out.println("Задача 3");
        int year = 1200;
            if (year > 1584) {
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    System.out.println(year + " год является високосным.");
            } else {
                System.out.println(year + " год не является високосным.");
            }
        } else {
            System.out.println("Год должен быть больше 1584.");
        }
        System.out.println("Задача 4");
            int deliveryDistance = 70;
            if (deliveryDistance < 20) {
                System.out.println("Потребуется 1 день для доставки.");
            } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
                System.out.println("Потребуется 2 дня для доставки.");
            } else if (deliveryDistance >= 60 && deliveryDistance < 100) {
                System.out.println("Потребуется 3 дня для доставки.");
            } else {
                System.out.println("Доставки нет.");
            }
        System.out.println("Задача 5");
            int monthNumber = 10;
            switch (monthNumber) {
                case 12:
                case 1:
                case 2:
                    System.out.println("Зима.");
                    break;
                case 3:
                case 4:
                case 5:
                    System.out.println("Весна.");
                    break;
                case 6:
                case 7:
                case 8:
                    System.out.println("Лето.");
                    break;
                case 9:
                case 10:
                case 11:
                    System.out.println("Осень.");
                    break;
                default:
                    System.out.println("Такого месяца не существует.");
            }
    }
}
