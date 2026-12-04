#five_letter_words
userInput = input("Enter a sentence: ")

characters = []

for index in range(len(userInput)):
	characters.append(userInput[index])

print(characters)

fiveLetterCount = 0
count = 0

for letter in range(len(characters)):
	if characters[letter] != ' ':
		count += 1
	else:
		if count >= 5:
		fiveLetterCount += 1

	count = 0

if count >= 5:
	fiveLetterCount += 1

print("There are", fiveLetterCount, " words with 5 or more letters")