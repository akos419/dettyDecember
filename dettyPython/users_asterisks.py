#users_asterisks

users_input = []
count=0
while(True):
	user = int(input("Enter a number: "))
	if(user>=1 and user<=15):
		users_input += [user]
		count+=1
	elif user == 22:
		break
	else: print("Invalid input")

for index in range(count):
	for star in range(users_input[index]):
		print("*", end = " ")
	print()


