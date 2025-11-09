
package array_translation_app;


public class Array_Translation_App {

    
    public static void main(String[] args) {
        
        String[] englishWords = {"sky", "run", "study" , "music", "dog"};
        
        
        String[][] translatedWords = {
                
              // DUTCH    FRENCH   ITALIAN
                {"hemel", "ciel", "cielo"}, // = SKY
                {"studie", "etude", "studia"}, // = STUDY
                {"muziek", "musique",  "musica"}, // = MUSIC
                {"hond", "chien", "cane"}  // = DOG
                
        
            };
         // Display the table header
        System.out.println("WORD IN ENGLISH\t\tDUTCH\tFRENCH\tITALIAN");
        System.out.println("--------------------------------------------------------");
        
        // Display each english word with all data in one row
        for (int i = 0; i < englishWords.length; i++) {
            
            // Get all the words from the other languages
            int total = 0;
            for (int j = 0; j < translatedWords[i].length; j++){
              
            }
            // Display all words in there correct row 
            System.out.println(englishWords[i] + "t\t" + translatedWords[i][0]
                    + "t\t" + translatedWords[i][1] + "\t" + translatedWords[i][2] 
                   
                    
            );
         
        }
    }    
}