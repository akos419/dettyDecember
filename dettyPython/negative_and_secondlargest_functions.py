#negative_and_secondlargest_functions

def negative_counting(numbers):
	negative_counter = 0

	for index in range(len(numbers)):
		if numbers[index]<0:
			negative_counter += 1

	return negative_counter

test  = [1,2,-4,-905,-3,-2,-1]

print(f"There are { negative_counting(test)}  negative numbers in the test array")

def second_largest_in(numbers):
	largest = numbers[0]
	second_largest = numbers[0]

	for index in range(len(numbers)):
		if numbers[index]>largest:
			second_largest = largest
			largest = numbers[index]
	
	return second_largest

print(f"The second largest number in the test array is {second_largest_in(test)}")