#breakfast_day_two

def is_in_love(flower1,flower2):
	result = True
	if((flower1%2==0 and flower2%2==1) or (flower1%2==1 and flower2%2==0)):
		result = True
	else: result = False
	return result

print(is_in_love(3,5));