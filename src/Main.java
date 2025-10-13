import org.w3c.dom.ls.LSOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1 заданиие
        int firstFriday = 3;
        int commonDay = 31;
        for (int i = firstFriday; i <= commonDay; i = i + 7) {
            System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
        }
        //2 задание
        int distance = 42195;
        int checkPoint = 500;
        int a = 0;
        do {
            a++;
            System.out.println(a + "«Держитесь! Осталось " + (distance - checkPoint) + " метров»");
            distance = distance - checkPoint;
        } while (distance > checkPoint);

        for (int i = 42195; i >= 0; i = i - 500) {

            System.out.println("«Держитесь! Осталось " + i + " метров»");
        }
        //3 задание
        int money = 1500;
        int day = 1;
        while (money > 100) {
            day++;
            if (day % 5 == 0) {
                continue;
            }
            money = money - 100;
        }
        System.out.println("Вашей суммы достаточно для " + day + " дней парковки");

        int money1 = 1500;
        int day1 = 1;
        int i = 0;
        for (; money1 > 100; i++) {
            day1++;
            if (day1 % 5 != 0) {
                money1 = money1 - 100;
            }
        }
        System.out.println("Вашей суммы достаточно для " + day1 + " дней парковки");
        //4 задание
        int month = 0;
        float total = 0f;
        while (true) {
            month++;
            total = total + 15000;
            if (month % 6 == 0) {
                total = total * 1.07f;
            }
            System.out.println("за " + month + " месяц вышло " + total);
            if (total > 12_000_000) {
                break;
            }
        }
        //5 задание
        int charge = 20;
        int minute = 0;
        int overhets = 0;
        while (charge < 100 || overhets == 3) {
            minute++;
            if (minute % 10 == 0) {
                overhets++;
                charge = charge - 2;
                if (overhets == 3) {
                    System.out.println("Заряд прекращен. Текущий заряд " + charge + " %");
                    break;
                }
                System.out.println("перегрев батареи");
                continue;
            }
            charge = charge + 2;
            if (charge == 3) {
            }
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}