const prompt = require("prompt-sync")();

let choice = 0;
let balance = 1000;
let deposit;
let withdrawal;

while (choice !== 4) {
    console.log("\n===Welcome to ATM!===\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit\n");
    choice = Number(prompt("Choose an Option: "));

    switch (choice) {
        case 1:
            deposit = Number(prompt("\nHow much do you want to deposit: "));
            balance += deposit;
            console.log("\nDeposit successful!!");
            break;
        case 2:
            withdrawal = Number(prompt("How much do you want to withdraw: "));
            if (withdrawal <= balance) {
                balance -= withdrawal;
                console.log("\nWithdrawal Successful!!");
            } else {
                console.log("\nInsufficient Balance");
            }
            break;
        case 3:
            console.log("Your balance is  " + balance + " Naira");
            break;
        case 4:
            console.log("\nThank you for using our ATM machine");
            break;
        default:
            console.log("\nInvalid input");
            break;
    }
}