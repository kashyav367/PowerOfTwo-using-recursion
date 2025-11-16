function powerOfTwo(n){

    if(n == 1) {
        // console.log('line-4',n)
        return true;
    }

    else if(n < 1 || (n % 2 != 0)){
        return false;
    }

    return powerOfTwo(n/2);

}

console.log(powerOfTwo(8));