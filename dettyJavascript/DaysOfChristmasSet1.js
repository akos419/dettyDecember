//DaysOfChristmasSet1

function printDay(day) {

    let days = [
        "A partridge in a pear tree",
        "Two turtle doves",
        "Three French hens",
        "Four calling birds",
        "FIVE GOLDEN RINGS!",
        "Six geese a-laying",
        "Seven swans a-swimming",
        "Eight maids a-milking",
        "Nine ladies dancing",
        "Ten lords a-leaping",
        "Eleven pipers piping",
        "Twelve drummers drumming"
    ];

    for (let content = day - 1; content >= 0; content--) {
        console.log(days[i]);
    }
}


for (let day = 1; day <= 12; day++) {

    console.log(`On the ${day} day of Christmas, my true love sent to me:`);

    printDay(day);

    console.log("\n");
}
