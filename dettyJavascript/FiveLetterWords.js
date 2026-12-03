
let userInput = prompt("Enter a sentence:");

let characters = [];

for (let index = 0; index < userInput.length; index++) {
    characters[index] = userInput[index];
}

console.log(characters);

let fiveLetterCount = 0;
let count = 0;

for (let letter = 0; letter < characters.length; letter++) {

    if (characters[letter] !== ' ') {
        count++;
    }
    else {
        if (count >= 5) {
            fiveLetterCount++;
        }

        count = 0;
    }
}

if (count >= 5) {
    fiveLetterCount++;
}

console.log("There are " + fiveLetterCount + " words with 5 or more letters");
