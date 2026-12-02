//NumberGuessingGame
const prompt = require("prompt-sync")();

let answer = 1901;

let userGuess = Number(prompt("Try and guess the secret number: "));

	if(userGuess==answer){
	console.log("You have defied all odds and gotten the answer on first try");
	}
	else{
		while(true){
			if(userGuess>answer){
			console.log("Guess lower broski, your guess is too high");
			}
			else if(userGuess<answer){
			console.log("Guess higher broski, your guess is too low");
			}
			else if(userGuess==answer){
			console.log("You have defied all odds and gotten the answer");
			break;
			}
			userGuess = Number(prompt("Try again my guy: "));
		}
	}

