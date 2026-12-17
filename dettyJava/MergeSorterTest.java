import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MergeSorterTest{

	@Test
	public void testThatChecksTwoSortedArraysMergedAndSorted(){
	
	int[] first = {1,3,5,7,9};
	int[] second = {2,4,6,8,10};

	int[] actualMergedArray = MergeSorter.mergeSorted(first,second);
	int[] expectedMergedArray = {1,2,3,4,5,6,7,8,9,10};

	assertArrayEquals(actualMergedArray, expectedMergedArray);
	}

	@Test
	public void testThatChecksModeIsMostOccurringNumberInArray(){
	
	int[] setOfNumbers = {1,2,2,3,3,3,4,4,5,1,6,7};

	int actualResult = MergeSorter.modeOf(setOfNumbers);

	int expectedResult = 3;

	assertEquals(actualResult,expectedResult);
	}
}
