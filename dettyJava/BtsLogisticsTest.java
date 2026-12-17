import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class BtsLogisticsTest{

	@Test	
	public void testThatChecksRidersWages(){

	BtsLogistics btslog = new BtsLogistics();

	int actual = btslog.ridersWages(80);
	int expectedResult = 45000;

	Assertions.assertEquals(actual, expectedResult);
	}

}