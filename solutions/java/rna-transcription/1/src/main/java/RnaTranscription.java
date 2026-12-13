class RnaTranscription {

    String transcribe(String dnaStrand) {
        StringBuilder rna = new StringBuilder();

        for (char c : dnaStrand.toCharArray()) {
            if (c == 'A') {
                rna.append('U');
            } else if (c == 'T') {
                rna.append('A');
            } else if (c == 'G') {
                rna.append('C');
            } else if (c == 'C') {
                rna.append('G');
            } else {
                throw new IllegalArgumentException("Invalid nucleotide: " + c);
            }
        }
        return rna.toString();
    }
}