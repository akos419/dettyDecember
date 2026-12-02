#number_guessing_game

answer = 1901;

user_guess = int(input("Try and guess the secret number: "))

if user_guess==answer:
	print("You have defied all odds and gotten the answer on the first try")
else:
	while(true):
		if user_guess>answer:
			print("Guess lower broski, you guessed too high")
		elif user_guess<answer:
			print("Guess higher broski, you guessed too low")
		elif user_guess==answer:
			print("YOU HAVE GOTTEN THE ANSWER SKILLOOOOOOOOO")
		user_guess = int(input("Try again skillo: "))

