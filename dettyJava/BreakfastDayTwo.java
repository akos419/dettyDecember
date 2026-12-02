public class BreakfastDayTwo{
	public static boolean isLove(int flower1, int flower2){
	
	boolean result;
	if((flower1%2==0 && flower2%2==1) || (flower1%2==1 && flower2%2==0)){
	result = true;
	}
	else{
	result = false;
	}
	return result;
	}

	public static void main(String[] args){
	boolean test = isLove(3,9);
	
	System.out.print(test);
	}
}