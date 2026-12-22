//DiceRoller.js

let sums = new Array(13).fill(0);

for (count = 0; count < 36000000; count++) {
	let sum = 0;
	
	for(diceRoll = 0; diceRoll < 2; diceRoll++) {
        let number = Math.floor(Math.random() * 6) + 1;
        sum += number;
	}

	sums[sum]++;
}

let result = "\t";

for (let count = 1; count <= 6; count++) {
    result += count + "\t";
}
result += "\n";

for (let row = 1; row <= 6; row++) {
    result += row + "\t";

    for (let column = 1; column <= 6; column++) {
        let sum = row + column;
        result += sums[sum] + "\t";
    }
    result += "\n";
}

console.log(result);
