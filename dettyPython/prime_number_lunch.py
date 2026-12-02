number = int(input("Enter number: "))
prime_counter = 0

for factor in range(1, number + 1):
    if number % factor == 0:
        prime_counter += 1

if prime_counter == 2:
    print("It is a prime number")
    print("The prime numbers from 1 to", number, "are:")
    for counter in range(1, number + 1):
        prime_counter = 0
        for factor in range(1, counter + 1):
            if counter % factor == 0:
                prime_counter += 1
        if prime_counter == 2:
            print(counter)
else:
    print("It is not a prime number")