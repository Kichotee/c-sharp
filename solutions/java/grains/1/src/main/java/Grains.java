import java.math.BigInteger;

class Grains {

    BigInteger grainsOnSquare(final int square) {
        if(square < 1 || square > 64){
            throw new IllegalArgumentException("square must be between 1 and 64");
        }
        if(Math.abs(square) != square){
            throw new IllegalArgumentException("square must be between 1 and 64");
        }
       return BigInteger.valueOf(2).pow(square-1);
    }

    BigInteger grainsOnBoard() {
        BigInteger total = BigInteger.ZERO;
        for (int i = 1; i < 65; i++) {
            BigInteger grainsOnSingleSquare= grainsOnSquare(i);
            total= total.add(grainsOnSingleSquare);
        }
        return total;
    }

}
