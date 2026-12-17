#days_of_christmas_set1

def print_day(day):

    days = [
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
    ]

    for content in range(day - 1, -1, -1):
        print(days[content])


for day in range(1, 13):

    print(f"On the {day} day of Christmas, my true love sent to me:")

    print_day(day)

    print()
    print()
