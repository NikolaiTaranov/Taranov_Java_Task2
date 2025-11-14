import java.util.Scanner;

public class Task2 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Введите два целых числа: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        boolean check = true;
        while (check){
            menu();
            int i = scanner.nextInt();
            switch (i){
                case 1:
                    comparator(a, b);
                    break;
                case 2, 3, 4, 5:
                    calculator(i, a, b);
                    break;
                default:
                    check = false;
                    break;
            }
        }

    }

    public static void comparator(int a, int b){
        if (a > b) System.out.println("a > b");
        else if (a < b) System.out.println("a < b");
        else System.out.println("a = b");
    }

    public static void calculator(int i, int a, int b){
        switch (i){
            case 2:
                System.out.println("a + b = " + (a + b));
                break;
            case 3:
                System.out.println("a - b = " + (a - b));
                break;
            case 4:
                if (b == 0){
                    System.out.println("Нельзя делить на ноль. Попробуйте перезапустить программу и ввести другое число.");
                    break;
                } else {
                    System.out.println("a / b = " + (a / b));
                    break;
                }
            case 5:
                System.out.println("a * b = " + (a * b));
                break;
        }
    }

    public static void menu(){
        System.out.println("Введите номер опции:");
        System.out.println( "1.Сравнение" + "\n" +
                "2.Сложение" + "\n" +
                "3.Вычитание" + "\n" +
                "4.Деление" + "\n" +
                "5.Умножение" + "\n" +
                "0.Выход");
    }
}
