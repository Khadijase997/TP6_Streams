package EX7;

import java.util.*;

public class MainEX7 {

	public static void main(String[] args) {
		List<String> noms = Arrays.asList("Bob", "Alice", "Charlie", "Amina");
		System.out.println("Liste : " + noms);
		 Optional<String> premierAvecA = noms.stream()
		            .filter(nom -> nom.startsWith("A"))
		            .findFirst(); 
		 System.out.println("Résultat : " + premierAvecA.orElse("Aucun"));

	}

}
