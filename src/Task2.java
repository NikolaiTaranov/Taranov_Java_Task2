import java.util.Scanner;

public class Task2 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean mainMenu = true;
        while (mainMenu) {
            System.out.println("\n" +
                    "Что хотите выполнить:" + "\n" +
                    "1.Операции с целыми числами" + "\n" +
                    "2.Сравнить строки" + "\n" +
                    "3.Вывести четные числа целочисленного массива" + "\n" +
                    "0.Выйти");
            int j = scanner.nextInt();
            if (j == 1) {
                boolean check = true;
                while (check) {
                    System.out.println("Введите два целых числа: ");
                    int a = scanner.nextInt();
                    int b = scanner.nextInt();
                    menu();
                    int i = scanner.nextInt();
                    IntOprions intOprions = new IntOprions(a, b, i);
                    switch (i) {
                        case 1:
                            intOprions.comparator();
                            break;
                        case 2, 3, 4, 5:
                            intOprions.calculator();
                            break;
                        case 6:
                            check = false;
                            break;
                        default:
                            check = false;
                            mainMenu = false;
                            break;
                    }
                }
            } else if (j == 2) {
                scanner.nextLine();
                System.out.println("Введите две строки для сравнения:");
                System.out.print("Первая строка: ");
                String a = scanner.nextLine();
                System.out.print("Вторая строка: ");
                String b = scanner.nextLine();
                CompareStr compareStr = new CompareStr(a, b);
                compareStr.compare();
            } else if (j == 3) {
                ArrayCheck arrayCheck = new ArrayCheck();
                arrayCheck.check();
            } else if (j == 0){
                break;
            } else {
                System.out.println("Введите число из меню");
            }
        }
    }


    public static void menu(){
        System.out.println("Введите номер опции:");
        System.out.println( "1.Сравнение" + "\n" +
                "2.Сложение" + "\n" +
                "3.Вычитание" + "\n" +
                "4.Деление" + "\n" +
                "5.Умножение" + "\n" +
                "6.Назад" + "\n" +
                "0.Выход");
    }
}
