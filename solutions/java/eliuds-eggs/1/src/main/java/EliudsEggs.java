public class EliudsEggs {
    public int eggCount(int number) {
        String binaryEggs Integer.toBinaryString(number);
        int total = 0;
        for (spot: binaryEggs){
            if(spot == "1"){
                total ++;
            }
        }
        return total;
    }
}
