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
        int totalDistance = 42_195;
        int step = 500;
        // Вариант do-while:
        System.out.println("Вариант do-while:");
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
        System.out.println("Вариант for:");
        // Аналогично меняем условие в for, чтобы захватить момент превышения
        for (int coveredDistance = 0; coveredDistance < totalDistance +
                step; coveredDistance += step) {
            int remaining = totalDistance - coveredDistance;
            if (remaining < 0) remaining = 0;

            System.out.println("Держитесь! Осталось " + remaining + " метров");
        }


        System.out.println("\n" + "Задача 3");

        int dayCount = 1; //счетчик дней
        int budget = 1100; // общий бюджет
        int moneyCount = budget; // счетчик денег
        // Вариант while
        System.out.println("Вариант while:");
        // Пока денег >= 100, платим
        while (moneyCount >= 100) {
            // Проверка 5го дня
            if (dayCount % 5 == 0) {
                dayCount++; // Переходим к след дню
                continue; // Пропускаем вычитание денег (бесплатный день)
            }
            // Если не 5-й день, платим 100
            moneyCount = moneyCount - 100;
            dayCount++; // Переходим к след дню
        }
        // Так как цикл прервался, когда день еще не начался, вычитаем 1
        int totalDays = dayCount - 1;
        System.out.println("При сумме " +
                budget + "руб. доступна парковка на " + totalDays + " дней");

        //вариант for
        System.out.println("Вариант for:");
        // Переменная dayCount уже объявлена, пишем условие и действие
        for (; moneyCount >= 100; dayCount++) {
            // Проверка 5го дня
            if (dayCount % 5 == 0) {
                dayCount++; // Переходим к след дню
                continue; // Пропускаем вычитание денег (бесплатный день)
            }
            // Если не 5-й день, платим 100
            moneyCount = moneyCount - 100;
            dayCount++; // Переходим к след дню
        }
        // int totalDays = dayCount - 1 объявили выше, поэтмоу не повторяем
        System.out.println("При сумме " +
                budget + "руб. доступна парковка на " + totalDays + " дней");


        System.out.println("\n" + "Задача 4");

        int month = 0; // счетчик месяца
        int total = 0; // сумма накоплений
        int monthSum = 15000; // ежемесячный взнос

        // Пока условия соблюдается - цикл бесконечный
        while (true) {
            total = total + monthSum; // прибавляем ежемесячный взнос к сумме накоплений
            month++;  // увеличиваем счетчик месяца на 1 каждую итерацию

            //каждые 6 мес прибавляем 7 процентв к сумме накоплений
            if (month % 6 == 0) {
                total = total + (total * 7 / 100);
            }
            System.out.println("Месяц " + month + ", сумма " + total + " руб.");
            // как накопили 12_000_000 или болье - прерываем цикл и выходим из него.
            if (total >= 12_000_000) {
                break;
            }
        }
        System.out.println("Понадобится " +
                month + " месяца, чтобы накопить " + total + " руб.");


        System.out.println("\n" + "Задача 5");

        int charge = 20;      // начальный заряд
        int minute = 0;       // счётчик минут
        int overheats = 0;    // счётчик перегревов

        // Пока заряд меншье 100 и перегрев меньше или равно 3, цикл работает
        while (charge < 100 && overheats <= 3) {
            minute++; // Прошла ещё одна минута времени
            // 1. Проверяем, случился ли перегрев (минуты 10, 20, 30...)
            if (minute % 10 == 0) {
                overheats++; // Считаем ерегрев
                System.out.println(minute + " минут, заряд " +
                        charge + " %, " + overheats + "-й перегрев, зарядка прервана");
                // Вложенный условный оператор! Если перегревов больше 3 — завершаем
                if (overheats > 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }
            }
            // 2. Проверяем, идёт ли сейчас пауза (минуты 10, 11, 20, 21...)
            // Если остаток от деления 0 или 1 (1 считаем чтобы считалось 2 минуты, потому что 1 минута автоматом на перегреве) — зарядку пропускаем
            if (minute >= 10 && (minute % 10 == 0 || minute % 10 == 1)) {
                continue;
            }
            // 3. Обычная зарядка: +2% (если не пауза = не сработал continue)
            charge += 2;
            System.out.println("Минута " + minute + ", заряд " + charge + "%");
        }
        // Выводим итог
        System.out.println("Время зарядки составило " + minute + " минут");

    }
}