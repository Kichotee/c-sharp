public class EliudsEggs {
    public int eggCount(int number) {
        String binaryEggs = Integer.toBinaryString(number);
        int total = 0;

        for (int i = 0; i < binaryEggs.length(); i++) {
            if (binaryEggs.substring(i, i+1) == "1"){

                total ++;
            }
        }
        return total;
    }
}
