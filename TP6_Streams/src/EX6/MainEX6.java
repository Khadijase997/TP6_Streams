package EX6;

import java.util.*;
import java.util.stream.*;

public class MainEX6 {

	public static void main(String[] args) {
		List<String> noms = Arrays.asList("Alice", "Bob", "Charlie");
		System.out.println("Liste d'origine : " + noms);
		 String fusion = noms.stream()
		            .collect(Collectors.joining(","));
		 System.out.println("Résultat : " + fusion);
	
	}

}
