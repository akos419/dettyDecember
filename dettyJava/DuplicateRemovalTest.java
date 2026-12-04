import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class DuplicateRemovalTest{

	@Test
	public void testThatChecksIfFunctionRemovesDuplicates(){
	
	DuplicateRemoval remover = new DuplicateRemoval();

	int[] numbers = {1,2,2,3,1};
	int[] actual = remover.removeDuplicateIn(numbers);
	int[] expected = {1,2,3};

	assertArrayEquals(actual, expected);
	}
}
