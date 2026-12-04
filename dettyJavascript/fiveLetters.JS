function countLongWords(sentence) {
    let count = 0;
    let wordLength = 0;
    for (let number = 0; number < sentence.length; number++) {
        if (sentence[number] === " ") {
            if (wordLength > 5) {
                count++;
            }
            wordLength = 0;
        } else {
            wordLength++;
        }
    }
    if (wordLength > 5) {
        count++;
    }
    return count;
}
console.log(countLongWords("It's not getting funny any longer again"));