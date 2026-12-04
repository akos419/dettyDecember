public class SumOfFives{
	public static void main(String[] args){
	
	int sum = 0;
	for(int number=1;number<101;number++){
		if(number%5==0){
		sum+=number;
		}
	}
	System.out.printf("The sum of numbers divisible by 5 from 1 to 100 is %d%n", sum);
	}
}