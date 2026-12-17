#days_of_christmas_set2

days = [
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
]

for day in range(1, len(days) + 1):
    print(f"On the {day} day of Christmas, my true love sent to me ", end="")
    for content in range(day - 1, -1, -1):
        print(days[content] + ", ", end="")

    print()
    print()
