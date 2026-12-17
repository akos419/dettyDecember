public class DaysOfChristmasSet1{
	public static void main(String[] args){
	
	String[] days = {"A patridge in a pear tree","Two turle doves","Three French hens","Four calling birds","FIVEEE GOLDEN RINGSSSS","Six geese a-laying","Seven swans a-swimming","Eight maids a milking","Nine ladies dancing","Ten lords a-leaping","Eleven pipers piping","Twelve drummers drumming"};

	for(int day = 1;day<days.length+1;day++){
		System.out.printf("On the %d day of Christmas, my true love sent to me ", day);
		for(int content = day-1;content>=0;content--){
			System.out.print(days[content] + ", ");
		}
		System.out.println();
		System.out.println();
	}
	}
}