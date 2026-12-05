let total = 0;
for (let number = 1; number <= 100; number++) {
    if (number % 5 === 0) {
        total = total + number;
    }
}
console.log(total);