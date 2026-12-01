#to_upper_case_function

def to_upper_case(text):
	uppercase  = ['A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z']
	lowercase = ['a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z']

	converted_text = ""
	for letter in text:
		for index in range(len(lowercase)):
			if letter == lowercase[index]:
				converted_text += uppercase[index]
				break
			if index == len(lowercase)-1:
				converted_text += letter
	return converted_text
test = "shawarms#$"

print(to_upper_case(test))