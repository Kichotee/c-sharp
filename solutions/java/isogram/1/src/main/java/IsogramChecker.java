
class IsogramChecker {

    boolean isIsogram(String phrase) {
        String wholePhrase = "";

        String[] phraseArray = phrase.toLowerCase().split("");

        for (var item : phraseArray) {

            if (item.matches("[a-z]")) {

                if (wholePhrase.contains(item)) {
                    return false;
                }

                wholePhrase += item;
            }
        }

        return true;
    }
}
