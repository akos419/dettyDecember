
let firstNumber = 0;
let secondNumber = 1;

console.log(firstNumber);
console.log(secondNumber);

let nextNumber = firstNumber + secondNumber;

while (nextNumber < 100) {

    console.log(nextNumber);

    firstNumber = secondNumber;
    secondNumber = nextNumber;

    nextNumber = firstNumber + secondNumber;
}
