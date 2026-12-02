choice = 0
balance = 1000

while choice != 4:
	print("""
	===Welcome to ATM!===
	1. Deposit
	2. Withdraw
	3. Check Balance
	4. Exit""")	
	choice = int(input("Choose an Option: "))

	match choice:
		case 1:
			amount_to_deposit = int(input("\nHow much do you want to deposit: "))
			balance += amount_to_deposit
			print("\nDeposit successful!!")
		case 2:
			withdrawal_amount = int(input("How much do you want to withdraw: "))
			if withdrawal_amount <= balance:
				balance -= withdrawal_amount
				print("\nWithdrawal Successful!!")
			else: print("\nInsufficient Balance")
		case 3: print("Your balance is", balance, "Naira")
		case 4: print("\nThank you for using our ATM")