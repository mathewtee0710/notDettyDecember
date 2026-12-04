let firstNumber = 0;
let secondNumber = 1;
while (firstNumber <= 100) {
    console.log(firstNumber);
    let nextNumber = firstNumber + secondNumber;
    firstNumber = secondNumber;
    secondNumber = nextNumber;
}