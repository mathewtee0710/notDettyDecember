const prompt = require("prompt-sync")();
let people = Number(prompt("Number of people: "));
let pizzaType = prompt("Pizza type (Sapa size / Small Money / Big Boys / Odogwu): ");
let slices;
let pricePerBox;
if (pizzaType === "Sapa size") {
    slices = 4;
    pricePerBox = 2500;
} else if (pizzaType === "Small Money") {
    slices = 6;
    pricePerBox = 2900;
} else if (pizzaType === "Big Boys") {
    slices = 8;
    pricePerBox = 4000;
} else {
    slices = 12;
    pricePerBox = 5200;
}
let boxes = 0;
let totalSlices = 0;
while (totalSlices < people) {
    boxes = boxes + 1;
    totalSlices = totalSlices + slices;
}
let leftover = totalSlices - people;
let price = boxes * pricePerBox;

console.log("Number of boxes of pizza to buy = " + boxes + " boxes");
console.log("Number of leftover slices after serving = " + leftover + " slices");
console.log("Price = " + price);