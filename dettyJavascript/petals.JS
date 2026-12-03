function inLove(flower1, flower2) {
    if (flower1 % 2 === 0 && flower2 % 2 === 1) {
        return true;
    }
    if (flower1 % 2 === 1 && flower2 % 2 === 0) {
        return true;
    }
        return false;
}
console.log(inLove(1, 4));
console.log(inLove(2, 2));