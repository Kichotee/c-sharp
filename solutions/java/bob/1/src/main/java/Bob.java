class Bob {

    String hey(String input) {
       String trimmedInput = input.trim();
          if(!trimmedInput.equals(trimmedInput.toLowerCase()) && trimmedInput.equals(trimmedInput.toUpperCase()) && trimmedInput.endsWith("?")){
            return "Calm down, I know what I'm doing!";
        }
        else if(trimmedInput.endsWith("?") ){
            return "Sure.";
        } 
        else if(trimmedInput.isEmpty() || trimmedInput.isBlank()){
            return "Fine. Be that way!";
        }
        else if(trimmedInput.equals(trimmedInput.toUpperCase()) && !trimmedInput.equals(trimmedInput.toLowerCase())){
            return "Whoa, chill out!";
        }
        
        else {
            return "Whatever.";
        }
    }

}