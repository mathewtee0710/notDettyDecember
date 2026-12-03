const prompt = require("prompt-sync")();
let balance = 1000;

while (true) {
    let choice = Number(prompt("1. Deposit  2. Withdraw  3. Check Balance  4. Exit"));

    switch (choice) {
        case 1:
            let deposit = Number(prompt("Deposit amount: "));
            balance = balance + deposit;
            console.log("New balance: " + balance);
            break;
        case 2:
            let withdraw = Number(prompt("Withdraw amount: "));
            if (withdraw > balance) {
                console.log("Not enough balance");
            } else {
                balance = balance - withdraw;
                console.log("New balance: " + balance);
            }
            break;
        case 3:
            console.log("Balance: " + balance);
            break;
        case 4:
            console.log("Bye");
            break;
    }

    if (choice === 4) {
        break;
    }
}