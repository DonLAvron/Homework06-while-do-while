import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        int firstFriday = 3; // Любое число от 1 до 7
        // Мы начинаем с firstFriday и делаем шаг +7.
        // Условие day <= 31 гарантирует проход по месяцу.
        for (int day = firstFriday; day <= 31; day += 7) {
            System.out.println("Сегодня пятница, "
                    + day + "-е число. Необходимо подготовить отчет");
        }


        System.out.println("\n" + "Задача 2");
        int distanceCovered = 0;
        int totalDistance =  42_195;
        int step = 500;
        // Вариант do-while:
        do {
            // 1. Сначала увеличиваем дистанцию (пробежали очередной отрезок)
            // 2. Считаем, сколько осталось до финиша
            int remaining = totalDistance - distanceCovered;
            // Если отрицательное число (перелетели финиш), то осталось 0
            if (remaining < 0) remaining = 0;
            // 3. Выводим сообщение
            System.out.println("Держитесь! Осталось " + remaining + " метров");
            // 4. Увеличиваем дистанцию
            distanceCovered += step;
            // 5. Выполняем условие
        } while (distanceCovered < totalDistance + step);
        // цикл выведет сообщение даже для точки 42500 (где осталось 0 или отрицательное значение).

        //Вариант for:
        // Аналогично меняем условие в for, чтобы захватить момент превышения
        for (int coveredDistance = 0; coveredDistance  < totalDistance +
                step; coveredDistance += step) {
            int remaining = totalDistance - coveredDistance;
            if (remaining < 0) remaining = 0;

            System.out.println("Держитесь! Осталось " + remaining + " метров");
        }

        System.out.println("\n" + "Задача 3");

        int dayCount = 0;




    }
}