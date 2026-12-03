#replace_with_bool_function

def replace_with_bool(numbers):
	replaced_list = []
	for index in range(len(numbers)):
		if numbers[index]%2==0:
			replaced_list.append(True)
		else: replaced_list.append(False)

	return replaced_list

test = [12,3,4,5,9]

result = replace_with_bool(test)

print(result)