function isInLove(flower1,flower2){
	let result = true;
	if((flower1%2==0 && flower2%2==1) || (flower1%2==1 && flower2%2==0)){
	result = true;
	}
	else{
	result = false;
	}
	return result;
	}

	console.log(isInLove(12,3));
