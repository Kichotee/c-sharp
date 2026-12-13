class Acronym {

    String acronymDerived= "";
    Acronym(String phrase) {
        StringBuilder result = new StringBuilder();
        String[] phraseArray =phrase.replace("-", " ").replaceAll("\\p{Punct}", "").trim().split("\\s+");
        
        for (var item : phraseArray) {
            if (!item.isEmpty()) {
                result.append(Character.toUpperCase(item.charAt(0)));
            }
        }
        acronymDerived += result;
        
    }

    String get() {
        return acronymDerived;
    }

}
