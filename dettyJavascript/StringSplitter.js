
function splitString(text) {
    let characters = [];

    let count = 0;

    for (let index = 0; index < text.length; index++) {
        characters[index] = text[index];

        if (text[index] === ' ') {
            count++;
        }
    }

    let split = new Array(count + 1);

    let counter = 0;

    for (let index = 0; index < split.length; index++) {
        let word = "";

        for (let letter = counter; letter < characters.length; letter++) {

            if (characters[counter] !== ' ') {
                word += characters[counter];
                counter++;
            }
            else {
                counter++;
                break;
            }
        }

        split[index] = word;
    }

    return split;
}

let userInput = prompt("Enter a sentence:");

let result = splitString(userInput);

console.log(result);
