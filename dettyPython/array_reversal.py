#array_reversal
def reverseArray(numbers):

	for index in range(len(numbers) // 2):
		temporaryHolder = numbers[index]
		numbers[index] = numbers[len(numbers) - 1 - index]
		numbers[len(numbers) - 1 - index] = temporaryHolder

	return numbers


collection = [900, 12, 34, 506, 800]

result = reverseArray(collection)

print(result)