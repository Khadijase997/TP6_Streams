package EX2;

import java.util.*;
import java.util.stream.*;

public class MainEX2 {

	public static void main(String[] args) {
		List<String> noms = Arrays.asList("Alice", "Bob", "Charlie");
		System.out.println("Liste d'origine : " + noms);
		List<String> nomsMajuscules = noms.stream()
	            .map(String::toUpperCase)  
	            .collect(Collectors.toList());
		System.out.println("Noms en majuscules : " + nomsMajuscules);
	}

}
