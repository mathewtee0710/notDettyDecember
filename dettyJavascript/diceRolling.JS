let counts = new Array(13);
for (let number = 0; number < 13; number++) {
    counts[number] = 0;
}
for (let number = 0; number <= 36000000; number++) {
	let dice1 = Math.floor(Math.random() * 6) + 1;
	let dice2 = Math.floor(Math.random() * 6) + 1;
	let total = dice1 + dice2;
	counts[total]++;
}
console.log("Sum\tFrequency");
for(let number = 2; number <= 12; number++) {
	console.log(number + "\t" + counts[number]);
}
