function negativeCounting(numbers){
let negativeCounter = 0

for(let index = 0;index<numbers.length;index++){
	if(numbers[index]<0){
	negativeCounter++;
	}
}
return negativeCounter;
}

let test = [-1,2,3,-4,-5,-6,-7];
console.log("The test array is " + test);

let result = negativeCounting(test);

console.log("There are " + result + " negative numbers in the test array");

function secondLargestIn(numbers){
	let largest = numbers[0];	
	let secondLargest = numbers[0];

	for(let index=1;index<numbers.length;index++){
		if(numbers[index]>largest){
		secondLargest = largest;
		largest = numbers[index];
		}
	}
	return secondLargest;
}

let result1 = secondLargestIn(test);

console.log("The second largest number in the test array is " + result1);