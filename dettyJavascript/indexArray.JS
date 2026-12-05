function findIndex(array, value) {
    for (let number = 0; number < array.length; number++) {
        if (array[number] === value) {
            return number;
        }
    }
    return -1;
}

console.log(findIndex([10, 20, 30, 40], 30));
console.log(findIndex([10, 20, 30, 40], 99));