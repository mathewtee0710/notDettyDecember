function toUppercase(text) {
    let result = ""
    for (let number = 0; number < text.length; number++) {
        let letter = text[number];
        if (letter >= 'a' && letter <= 'z') {
            result = result + String.fromCharCode(text.charCodeAt(number) - 32)
        } else {
            reult = result + letter;
        }
    }
    return result;
}
const prompt = require("prompt-sync")(); 
let text = prompt("Enter text: ");
console.log(toUppercase(text));