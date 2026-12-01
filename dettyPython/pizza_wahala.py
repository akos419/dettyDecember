
number = int(input("Enter Number of guests: "))

sapaSize = 4
smallSize = 6
bigBoys = 8
odogwu = 12

numberOfBoxes = 0
remaining = 0
price = 0

print("--Enter Type of Pizza--")
print("1. Sapa Size")
print("2. Small Money")
print("3. Big Boys")
print("4. Odogwu")

choice = int(input("Enter your Choice: "))

match choice:
    case 1:
        numberOfBoxes = (number + sapaSize - 1) // sapaSize
        remaining = (numberOfBoxes * sapaSize) - number
        price = numberOfBoxes * 2500

    case 2:
        numberOfBoxes = (number + smallSize - 1) // smallSize
        remaining = (numberOfBoxes * smallSize) - number
        price = numberOfBoxes * 2900

    case 3:
        numberOfBoxes = (number + bigBoys - 1) // bigBoys
        remaining = (numberOfBoxes * bigBoys) - number
        price = numberOfBoxes * 4000

    case 4:
        numberOfBoxes = (number + odogwu - 1) // odogwu
        remaining = (numberOfBoxes * odogwu) - number
        price = numberOfBoxes * 5200

    case _:
        print("Invalid input")

if 1 <= choice <= 4:
    print(f"\nThe Amount of boxes of pizza that should be bought is {numberOfBoxes}")
    print(f"The remaining slices would be {remaining}")
    print(f"The total price is {price}")
