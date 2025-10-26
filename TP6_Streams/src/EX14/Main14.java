package EX14;
import java.util.*;

public class Main14 {

	public static void main(String[] args) {
		List<String> mots = Arrays.asList("hello", "world", "streams");
        char lettre = 'e';
        long count = mots.stream()
                .flatMap(mot -> mot.chars().mapToObj(c -> (char) c))  
                .filter(c -> c == lettre)  
                .count();
            
            System.out.println("Résultat : " + count + " occurrences de '" + lettre + "'");
           
	}

}
