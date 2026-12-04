function convertWord(text) {
    let words = new Array(4);
    let word = "";
    let count = 0;
    for (let num = 0; num < text.length; num++) {
        if (text[num] !== " ") {
            word += text[num];
        } else {
            words[count] = word;
            count++;
            word = "";
        }
    }
    if (text.length > 0) {
        words[count] = word;
    }
    return words;
}
let result = convertWord("This too shall pass");
console.log(result);