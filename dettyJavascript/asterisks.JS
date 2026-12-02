let result = "";
while (true) {
    const prompt = require("prompt-sync")();
    let num = Number(prompt("Enter number 1 to 15 (22 to stop): "));
    if (num === 22) {
        break;   
    }
    if (num < 1 || num > 15) {
        console.log("Invalid number");
        continue;
    } 
    let asterisks = "";
    for (let number = 0; number < num; number++) {
        asterisks = asterisks + "*";
    }
    result = result + asterisks + "\n";
}
console.log(result);