public class Task1 {
    public static void main(String[] args) {
        System.out.println("Привет, мир!");

        int age = 25;
        System.out.println("Мой возраст: " + age);

        // проверка, что возраст больше 0 и меньше 150
        if (age > 0 && age < 150) {
            System.out.println("Возраст корректный");
        } else {
            System.out.println("Возраст некорректный");
        }
    }
}