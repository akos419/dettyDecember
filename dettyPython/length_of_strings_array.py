#length_of_strings_array

def length_of_indexes(texts):
	lengths_array = []
	
	for index in range(len(texts)):
		if len(texts[index]) != 0:
			lengths_array.append(len(texts[index]))
		else: continue

	return lengths_array

test = ["apple",'basket','','david']

result = length_of_indexes(test)

print(result)