#fibonacci
firstNumber = 0
secondNumber = 1

print(firstNumber)
print(secondNumber)

nextNumber = firstNumber + secondNumber

while nextNumber < 100:
	print(nextNumber)

	firstNumber = secondNumber
	secondNumber = nextNumber

	nextNumber = firstNumber + secondNumber