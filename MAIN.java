import java.util.Scanner;

public class MAIN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Задача 1: Числа от 1 до 10 (for):");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        System.out.println("Задача 2: Сумма чисел от 1 до 100 (while):");
        int sum = 0;
        int number = 1;
        
        while (number <= 100) {
            sum += number;
            number++;
        }
        System.out.println("Сумма = " + sum + "\n");

        System.out.println("Задача 3: Ввод пароля (do-while)");
        String password;
        
        do {
            System.out.print("Введите пароль: ");
            password = scanner.nextLine();
            
            if (!password.equals("java123")) {
                System.out.println("Неверный пароль. Попробуйте снова.");
            }
        } while (!password.equals("java123"));
        
        System.out.println("Доступ разрешён!");

        scanner.close();
    }
}