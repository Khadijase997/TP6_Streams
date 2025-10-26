package EX5;

import java.util.*;
import java.util.stream.*;

public class MainEX5 {

	public static void main(String[] args) {
		List<String> mots = Arrays.asList("hi", "hello", "hey", "world");
		 System.out.println("Liste d'origine : " + mots);
		 List<String> motsLongs = mots.stream()
		            .filter(mot -> mot.length() > 3) 
		            .collect(Collectors.toList());
		 System.out.println("Mots avec longueur > 3 : " + motsLongs);
	}

}
