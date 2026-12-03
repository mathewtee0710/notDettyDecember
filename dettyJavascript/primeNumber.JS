const prompt = require("prompt-sync")();
let num = Number(prompt("Enter number: "));
let isPrime = true;
if (num < 2) {
    isPrime = false;
} else {
    for (let number = 2; number < num; number++) {
        if (num % number === 0) {
            isPrime = false;
            break;
        }
    }
}
if (isPrime) {
    console.log(num + " is a prime number");
} else {
    console.log(num + " is not a prime number");
}
console.log("Prime numbers from 1 to " + num + ":");
for (let digit = 2; digit <= num; digit++) {
    let prime = true;
    for (let number = 2; number < digit; number++) {
        if (digit % number === 0) {
            prime = false;
            break;
        }
    }
    if (prime) {
        console.log(digit);
    }
}