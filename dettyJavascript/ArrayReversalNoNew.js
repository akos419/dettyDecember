
function reverseArray(numbers) {

    for (let index = 0; index < numbers.length / 2; index++) {

        let temporaryHolder = numbers[index];

        numbers[index] = numbers[numbers.length - 1 - index];

        numbers[numbers.length - 1 - index] = temporaryHolder;
    }

    return numbers;
}

// Main program
let collection = [900, 12, 34, 506, 800];

let result = reverseArray(collection);

console.log(result);
