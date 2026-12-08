import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class CreditCardValidationTest{

@Test
public void testThatChecksTheLengthOfNumber(){

long testNumber = 4321098765432123L;

long[] actual = CreditCardValidation.isLengthToArray(testNumber);
long[] expected = {4,3,2,1,0,9,8,7,6,5,4,3,2,1,2,3};

Assertions.assertArrayEquals(actual,expected);
}

@Test
public void testThatChecksCardNumberStartsRightDigit(){

long testNumber = 4321098765432123L;
long[] array = CreditCardValidation.isLengthToArray(testNumber);

boolean actual = CreditCardValidation.checkFirstDigit(array);
boolean expected = true;

Assertions.assertEquals(actual,expected);
}

@Test
public void testThatReturnsMessageForCardType(){

long testNumber = 4321098765432123L;
long[] array = CreditCardValidation.isLengthToArray(testNumber);

String actual = CreditCardValidation.displayFirstDigitMessage(array);
String expected = "Visa Card";

Assertions.assertEquals(actual,expected);
}

@Test
public void testThactChecksGeneralValidityOfCardNumber(){

long testNumber = 4388576018410707L;

String actual = CreditCardValidation.generalValidity(testNumber);
String expected = "Valid";

Assertions.assertEquals(actual,expected);
}

}
