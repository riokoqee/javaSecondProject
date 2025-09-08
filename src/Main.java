import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Введите номер задания(1-10):");
        String numberTask = sc.nextLine();

        switch (numberTask) {
            case "1" -> firstTask();
            case "2" -> secondTask();
            case "3" -> thirdTask();
            case "4" -> fourthTask();
            case "5" -> fifthTask();
            case "6" -> sixthTask();
            case "7" -> seventhTask();
            case "8" -> eighthTask();
            case "9" -> ninthTask();
            case "10" -> tenthTask();

            default -> System.out.println("Такого задания нет.");
        }
    }
    public static void firstTask() {
        System.out.println("Введите число:");
        int number = sc.nextInt();
        sc.nextLine();

        int factorial = 1;

        while (number > 1) {
            factorial *= number;
            number -= 1;
        }

        System.out.println("Факториал данного числа равен: " + factorial);
    }
    public static void secondTask() {
        System.out.println("Введите число: ");
        int number = sc.nextInt();
        sc.nextLine();

        if (number <= 1) {
            System.out.println("False");
            return;
        }

        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        System.out.println(isPrime ?  "True" : "False");
    }
    public static void thirdTask() {
        int fib1 = 1;
        int fib2 = 1;

        System.out.println("Введите число:");
        int number = sc.nextInt();
        sc.nextLine();

        int i = 0;

        while (i < number - 2) {
            int fib_sum = fib1 + fib2;
            fib1 = fib2;
            fib2 = fib_sum;
            i = i + 1;
        }

        System.out.println("Значение этого элемента: " + fib2);
    }
    public static void fourthTask() {
        System.out.println("Введите строку");
        String word = sc.nextLine();

        String reversed = new StringBuilder(word).reverse().toString();
        System.out.println("Ваша строка в перевернутом виде: " + reversed);
    }
    public static void fifthTask() {
        System.out.println("Введите строку:");
        String word = sc.nextLine();

        int count = 0;
        word = word.toLowerCase();

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            if ("aeiouфеёиоуыэю".indexOf(c) != -1) {
                count++;
            }
        }

        System.out.println("Количество гласных в вашей строке: " + count);
    }

    public static void sixthTask() {
        System.out.println("Введите строку:");
        String word = sc.nextLine();

        if (word == null) {
            System.out.println("Строка не является палиндромом.");
            return;
        }

        String cleaned = word.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                System.out.println("Строка не является палиндромом.");
                return;
            }
            left++;
            right--;
        }
        System.out.println("Строка является палиндромом.");
    }

    public static void seventhTask() {
        System.out.println("Введите первое число:");
        int a = sc.nextInt();

        System.out.println("Введите второе число:");
        int b = sc.nextInt();
        sc.nextLine();

        int gcd = findGCD(a, b);
        System.out.println("НОД чисел " + a + " и " + b + " = " + gcd);
    }

    public static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }

    public static void eighthTask() {
        System.out.println("Введите начальное число:");
        int start = sc.nextInt();

        System.out.println("Введите конечное число:");
        int end = sc.nextInt();
        sc.nextLine();

        if (start > end) {
            System.out.println("Начальное число не может быть больше конечного.");
            return;
        }

        System.out.println("Чётные числа в диапазоне от " + start + " до " + end + ":");
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void ninthTask() {
        System.out.println("Введите строку:");
        String input = sc.nextLine();

        boolean isUnique = areAllCharactersUnique(input);

        if (isUnique) {
            System.out.println("Все символы в строке уникальны.");
        } else {
            System.out.println("В строке есть повторяющиеся символы.");
        }
    }

    public static boolean areAllCharactersUnique(String str) {
        str = str.toLowerCase(); // если не учитывать регистр — убери это
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (str.indexOf(c) != str.lastIndexOf(c)) {
                return false;
            }
        }
        return true;
    }

    public static void tenthTask() {
        System.out.println("Введите число:");
        int number = sc.nextInt();
        sc.nextLine(); // очистка буфера

        int sum = sumOfDigits(number);
        System.out.println("Сумма цифр числа: " + sum);
    }

    public static int sumOfDigits(int number) {
        number = Math.abs(number); // поддержка отрицательных чисел
        int sum = 0;

        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }

        return sum;
    }
}