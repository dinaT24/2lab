import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name;
        do {
            System.out.print("Введите имя: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Ошибка: имя не может быть пустым");
            }
        } while (name.isEmpty());
        int age = 0;
        while (true) {
            System.out.print("Введите возраст: ");
            String line = scanner.nextLine().trim();
            try {
                age = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: возраст должен быть целым числом");
                continue;
            }
            if (age >= 1 && age <= 150) {
                break;
            }
            System.out.println("Ошибка: возраст должен быть от 1 до 150");
        }

        String status;
        if (age > 18) {
            System.out.println("Пользователь совершеннолетний");
            status = "совершеннолетний";
        } else if (age < 18) {
            System.out.println("Пользователь несовершеннолетний");
            status = "несовершеннолетний";
        } else {
            System.out.println("Пользователь в возрасте 18 лет");
            status = "18 лет";
        }

        System.out.println(String.format("Имя: %s, Возраст: %d, Статус: %s", name, age, status));
    }
}
