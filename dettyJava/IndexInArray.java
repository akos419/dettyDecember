import java.util.Scanner;
import java.util.Arrays;

public class IndexInArray{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	
	String[] names = {"Kamdi","John","David","Carl","Rick","Grimes"};
	System.out.println(Arrays.toString(names));

	System.out.println("Enter a value from the above index: ");
	String user = input.nextLine();

	int index;
	for(index=0;index<names.length;index++){
		if(names[index].equals(user)){
		System.out.println("The index of that value is " + index);
		break;
		}
	}
		if(index == names.length){
		System.out.println(-1);
		}
	}
}