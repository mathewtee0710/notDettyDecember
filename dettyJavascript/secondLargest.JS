function sectionLargest(numbers) {
    let largest = numbers[0];
    let second = numbers[0];
    for (let num = 1; num < numbers.length; num++) {
        if (numbers[num] > largest) {
            second = largest;
            largest = numbers[num];          
        } else if (numbers[num] > second && numbers[num] !== largest) {
            second = numbers[num];
        }
    }
    return second;
}
console.log(secondLargest([10, 30, 4, 15, 9]));