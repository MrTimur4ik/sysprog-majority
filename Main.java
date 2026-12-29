import java.util.Scanner;

public class Main {
    static Integer majority(int[] numbers) {
        int candidate = 0;
        int balance = 0;
        // Выбираем кандидата, компенсируя разные элементы.
        for (int x : numbers) {
            if (balance == 0) candidate = x;
            if (x == candidate) balance++;
            else balance--;
        }

        int count = 0;
        for (int x : numbers) {
            if (x == candidate) count++;
        }
        return count > numbers.length / 2 ? candidate : null;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Размер массива:");
        int size = input.nextInt();
        if (size < 0) return;
        int[] numbers = new int[size];
        System.out.println("Введите элементы:");
        for (int i = 0; i < size; i++) numbers[i] = input.nextInt();

        Integer result = majority(numbers);
        if (result == null) System.out.println("Мажоритарного числа нет.");
        else System.out.println("Мажоритарное число: " + result);
    }
}
