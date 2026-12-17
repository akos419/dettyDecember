
public class DaysOfChristmas {
    public static void main(String[] args) {
        for (int day = 1; day <= 12; day++) {
            System.out.printf("On the %d day of Christmas, my true love sent to me:%n",day);
            printDay(day);
            System.out.println("\n");
        }
    }

    public static void printDay(int day) {
        String[] days = {"A partridge in a pear tree","Two turtle doves","Three French hens","Four calling birds",
            "FIVE GOLDEN RINGS!","Six geese a-laying","Seven swans a-swimming","Eight maids a-milking","Nine ladies dancing","Ten lords a-leaping","Eleven pipers piping","Twelve drummers drumming"};
        
        for (int i = day - 1; i >= 0; i--) {
            System.out.println(days[i]);
        }
    }
}
