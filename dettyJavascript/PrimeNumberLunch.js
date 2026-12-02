const prompt = require("prompt-sync")();

let number = prompt("Enter number: ");
let primeCounter = 0;

for (let factor = 1; factor <= number; factor++) {
    if (number % factor === 0) {
        primeCounter++;
    }
}

if (primeCounter === 2) {
    console.log("It is a prime number");
    console.log("The prime numbers from 1 to " + number + " are:");
    for (let counter = 1; counter <= number; counter++) {
        primeCounter = 0;
        for (let factor = 1; factor <= counter; factor++) {
            if (counter % factor === 0) {
                primeCounter++;
            }
        }
        if (primeCounter === 2) {
            console.log(counter);
        }
    }
} else {
    console.log("It is not a prime number");
}