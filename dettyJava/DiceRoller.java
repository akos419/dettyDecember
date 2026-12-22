import java.util.Random;
import java.util.Arrays;

public class DiceRoller{
	public static void main(String[] args){
	
	Random random = new Random();

	int[] sums = new int[13];

	for(int count = 0;count<36000000;count++){	
		int sum = 0;

		for(int diceRoll = 0;diceRoll<2;diceRoll++){
			int number = random.nextInt(1,7);
			sum += number;
		}
		sums[sum]++;
	}

	String result = "\t";

	for(int count=1;count<7;count++){result += count + "\t";
	}
	result += "\n";

	for(int row = 1;row<=6;row++){
		result += row + "\t";
		
		for(int column = 1;column<=6;column++){
			int sum = row+column;
			result += sums[sum] + "\t";
		}
		result += "\n";
	}
	System.out.println(result);
	}
}