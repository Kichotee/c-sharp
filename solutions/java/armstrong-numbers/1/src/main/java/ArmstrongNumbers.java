class ArmstrongNumbers {

    boolean isArmstrongNumber(int numberToCheck) {
        String numberString= String.valueOf(numberToCheck);

        var lengthOfNumber =  numberString.length();
        String[] numStringArray = numberString.split("");
        int total =0;
        
        for (String numStr : numStringArray) {
            Integer num =Integer.parseInt(numStr);
            total += (int) Math.pow(num, lengthOfNumber);
        }
        if (total==numberToCheck) {
            return true;
            
        }
        return false;
    }

}
