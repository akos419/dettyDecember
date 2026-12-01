public class BtsLogistics{

	public static int ridersWages(int numberOfDeliveries){
	int basePay = 5000;
	int totalPay = 0;

	if(numberOfDeliveries<50){
	totalPay = (numberOfDeliveries*160) + basePay;
	}
	else if(numberOfDeliveries>=50 &&numberOfDeliveries<60){
	totalPay = (numberOfDeliveries*200) + basePay;
	}
	else if(numberOfDeliveries>=60 &&numberOfDeliveries<70){
	totalPay = (numberOfDeliveries*250) + basePay;
	}
	else if(numberOfDeliveries>=70){
	totalPay = (numberOfDeliveries*500) + basePay;
	}
	return totalPay;
	}
	
	public static void main(String[] args){

	int deliveryNumber = 48;
	int result = ridersWages(deliveryNumber);

	System.out.println("The rider's total pay is " + result);
	}
}