
public class DaysOfChristmasSet2{
    public static void main(String[] args) {

        for (int day = 1; day <= 12; day++) {
            System.out.printf(
                "On the %d day of Christmas, my true love sent to me:%n",
                day
            );

            switch (day) {
                case 1: day1(); break;
                case 2: day2(); break;
                case 3: day3(); break;
                case 4: day4(); break;
                case 5: day5(); break;
                case 6: day6(); break;
                case 7: day7(); break;
                case 8: day8(); break;
                case 9: day9(); break;
                case 10: day10(); break;
                case 11: day11(); break;
                case 12: day12(); break;
            }
            System.out.println("\n");
        }
    }

    public static void day1() {
        System.out.println("A partridge in a pear tree");
    }

    public static void day2() {
        System.out.println("Two turtle doves");
        day1();
    }

    public static void day3() {
        System.out.println("Three French hens");
        day2();
    }

    public static void day4() {
        System.out.println("Four calling birds");
        day3();
    }

    public static void day5() {
        System.out.println("FIVE GOLDEN RINGS!");
        day4();
    }

    public static void day6() {
        System.out.println("Six geese a-laying");
        day5();
    }

    public static void day7() {
        System.out.println("Seven swans a-swimming");
        day6();
    }

    public static void day8() {
        System.out.println("Eight maids a-milking");
        day7();
    }

    public static void day9() {
        System.out.println("Nine ladies dancing");
        day8();
    }

    public static void day10() {
        System.out.println("Ten lords a-leaping");
        day9();
    }

    public static void day11() {
        System.out.println("Eleven pipers piping");
        day10();
    }

    public static void day12() {
        System.out.println("Twelve drummers drumming");
        day11();
    }
}
