class DifferenceOfSquaresCalculator {

    int computeSquareOfSumTo(int input) {
        int total =0;
        for (int i = 1; i <= input; i++) {
           total += i;
        }
        System.out.println(total);
        return (int) (Math.pow(total, 2));
        
    }

    int computeSumOfSquaresTo(int input) {
         double total =0d;
        for (int i = 1; i <= input; i++) {
           total += Math.pow(i, 2);
        }
        return (int) (total);
    }

    int computeDifferenceOfSquares(int input) {
       return computeSquareOfSumTo(input) - computeSumOfSquaresTo(input);
    }

}
