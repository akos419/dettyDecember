import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class DuplicateRemovalTest{

	@Test
	public void testThatChecksIfFunctionRemovesDuplicates(){
	
	DuplicateRemoval remover = new DuplicateRemoval();

	int[] numbers = {1,2,2,3,1};
	int[] actual = remover.removeDuplicateIn(numbers);
	int[] expected = {1,2,3};

	Assertions.assertEquals(actual, expected);
	}
}