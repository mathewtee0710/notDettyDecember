const gifts = [
    "a partridge in a pear tree",
    "two turtle doves",
    "three French hens",
    "four calling birds",
    "five gold rings",
    "six geese a-laying",
    "seven swans a-swimming",
    "eight maids a-milking",
    "nine ladies dancing",
    "ten lords a-leaping",
    "eleven pipers piping",
    "twelve drummers drumming"
];
const days = [
    "first", "second", "third", "fourth",
    "fifth", "sixth", "seventh", "eighth",
    "ninth", "tenth", "eleventh", "twelfth"
];
for (let day = 1; day <= 12; day++) {
    console.log("On the " + days[day - 1] + " day of Christmas, my true love gave to me:");
    let start;
    switch (day) {
        case 1: start = 0; break;
        case 2: start = 1; break;
        case 3: start = 2; break;
        case 4: start = 3; break;
        case 5: start = 4; break;
        case 6: start = 5; break;
        case 7: start = 6; break;
        case 8: start = 7; break;
        case 9: start = 8; break;
        case 10: start = 9; break;
        case 11: start = 10; break;
        case 12: start = 11; break;
    }
    for (let number = start; number >= 0; number--) {
        console.log(gifts[number]);
    }
    console.log("");
}
