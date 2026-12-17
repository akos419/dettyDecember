//DaysOfChristmasSet2

let days = [
    "A patridge in a pear tree",
    "Two turle doves",
    "Three French hens",
    "Four calling birds",
    "FIVEEE GOLDEN RINGSSSS",
    "Six geese a-laying",
    "Seven swans a-swimming",
    "Eight maids a milking",
    "Nine ladies dancing",
    "Ten lords a-leaping",
    "Eleven pipers piping",
    "Twelve drummers drumming"
];

for (let day = 1; day < days.length + 1; day++) {
    console.log(`On the ${day} day of Christmas, my true love sent to me `);
    for (let content = day - 1; content >= 0; content--) {
        console.log(days[content] + ", ");
    }

    console.log();
    console.log();
}
