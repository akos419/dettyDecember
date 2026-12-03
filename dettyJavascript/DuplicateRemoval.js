
function removeDuplicateIn(numbers) {

    let duplicate = new Array(numbers.length);

    let counter = 0;

    for (let index = 0; index < numbers.length; index++) {

        for (let parIndex = 0; parIndex < numbers.length; parIndex++) {

            if (duplicate[parIndex] === numbers[index]) {
                break;
            }

            if (parIndex === duplicate.length - 1) {
                duplicate[counter] = numbers[index];
                counter++;
            }
        }
    }

    let trueDuplicate = new Array(counter);

    for (let index = 0; index < trueDuplicate.length; index++) {
        trueDuplicate[index] = duplicate[index];
    }

    return trueDuplicate;
}

let test = [1, 2, 2, 3, 1];

let result = removeDuplicateIn(test);

console.log(result);
