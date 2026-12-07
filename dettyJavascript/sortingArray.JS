function mergeSorted(array1, array2) {
    let result = new Array(array1.length + array2.length);
    let num = 0;
    let number = 0;
    for (let digit = 0; digit < result.length; digit++) {
        if (number >= array2.length) {
            result[digit] = array1[num];
            num++;
        } else if (num >= array1.length) {
            result[digit] = array2[number];
            number++;
        } else if (array1[num] < array2[number]) {
            result[digit] = array1[num];
            num++;
        } else {
            result[digit] = array2[number];
            number++;
        }
    }  
    return result;          
}
console.log(mergeSorted([1, 3, 5], [2, 4, 6]));