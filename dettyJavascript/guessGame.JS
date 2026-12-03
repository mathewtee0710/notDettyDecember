const prompt = require("prompt-sync")();
let secret = 7;
while (true) {
    let guess = Number(prompt("Guess the number: "));
    if (guess === secret) {
        console.log("Correct");
        break;
    } else if (guess > secret) {
        console.log("Too high");
    } else {
        console.log("Too low");
    }
}