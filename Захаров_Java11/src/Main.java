import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Тестовое_здание_для_Aston");
        System.out.println("Выберете_задание:1,2,3");
        
        int choice = scanner.nextInt();
        
        if (choice == 1) {
            zadanie1(scanner);
        }
        
        else if (choice == 2) {
            zadanie2(scanner);
        }
       
        else if (choice == 3) {
            zadanie3();
        }
      
        else {
            System.out.println("Неверное значение");
        }
        
        scanner.close();
    }
    
    public static void zadanie1(Scanner scanner) {
        System.out.println("Задание_1 сравнение");
        
        System.out.println("Введи первое число (a):");
        int a = scanner.nextInt();
        
        System.out.println("Введи второе число (b):");
        int b = scanner.nextInt();
        
        System.out.println("Вывод");
        
        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a == b");
        }
               
        int summa = a + b;
        System.out.println(a + " + " + b + " = " + summa);
        
        int raznost = a - b;
        System.out.println(a + " - " + b + " = " + raznost);
        
        int umnozhenie = a * b;
        System.out.println(a + " * " + b + " = " + umnozhenie);
        
        if (b != 0) {
            double delenie = (double) a / b;
            System.out.println(a + " / " + b + " = " + delenie);
        } else {
            System.out.println("Деление невозможно");
        }
    }
    
    public static void zadanie2(Scanner scanner) {
        System.out.println("Задание_2 Сравнение_2");
        
        scanner.nextLine();
        
        System.out.println("Введи первую строку (a):");
        String a = scanner.nextLine();
        
        System.out.println("Введи вторую строку (b):");
        String b = scanner.nextLine();
        
        if (a.equals(b)) {
            System.out.println("Строки равны");
        } else {
            System.out.println("Строки не равны");
        }
        
        System.out.println("Первая строка: '" + a + "'");
        System.out.println("Вторая строка: '" + b + "'");
    }
    
    public static void zadanie3() {
        System.out.println("Задание_3 Поиск_четных_чисел");
        System.out.println("Поиск от 1 до 10");

        int[] numbers = new int[10];
        numbers[0] = 1;
        numbers[1] = 2;
        numbers[2] = 3;
        numbers[3] = 4;
        numbers[4] = 5;
        numbers[5] = 6;
        numbers[6] = 7;
        numbers[7] = 8;
        numbers[8] = 9;
        numbers[9] = 10;
        
        System.out.println("Весь массив чисел");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        
        System.out.println("Четные числа:");
        boolean nashliChetnye = false;
        
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                System.out.print(numbers[i] + " ");
                nashliChetnye = true;
            }
        }
        
        System.out.println();
        
        if (!nashliChetnye) {
            System.out.println("Четных чисел не найдено");
        } else {
            System.out.println("Все четные");
        }
    }
}