public class LogLevels {
    
    public static String message(String logLine) {
        String substringLogMessage=logLine.substring(logLine.indexOf(": ")+2);   
       
        return substringLogMessage.trim();
    }

    public static String logLevel(String logLine) {
         String[] arrayLogMessage=logLine.split(":");
        // System.out.println(substringLogMessage.trim());
        System.out.println(arrayLogMessage[0]);

        String message = arrayLogMessage[0].substring(arrayLogMessage[0].indexOf("[")+1, arrayLogMessage[0].indexOf("]"));
        
        
        return message.toLowerCase().trim();
      
    }

    public static String reformat(String logLine) {
        String formatMsg= "%s (%s)".formatted(message(logLine),logLevel(logLine));
        System.out.println(formatMsg);
        return formatMsg;
    }
}
