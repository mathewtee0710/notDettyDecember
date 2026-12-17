gifts = [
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
]
days = [
    "first", "second", "third", "fourth",
    "fifth", "sixth", "seventh", "eighth",
    "ninth", "tenth", "eleventh", "twelfth"
]
for day in range(1, 13):
    print("On the", days[day - 1], "day of Christmas, my true love gave to me:")
    match day:
        case 1:
            start = 0
        case 2:
            start = 1
        case 3:
            start = 2
        case 4:
            start = 3
        case 5:
            start = 4
        case 6:
            start = 5
        case 7:
            start = 6
        case 8:
            start = 7
        case 9:
            start = 8
        case 10:
            start = 9
        case 11:
            start = 10
        case 12:
            start = 11
    for number in range(start, -1, -1):
        print(gifts[number])
    print()
