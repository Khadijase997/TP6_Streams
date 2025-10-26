package EX9;
import java.util.*;
import java.util.stream.*;
public class MainEX9 {

	public static void main(String[] args) {
		 List<String> mots = Arrays.asList("a", "bb", "ccc", "dd", "eeee");
		 System.out.println("Liste d'origine : " + mots);
		 Map<Integer, List<String>> groupes = mots.stream()
		            .collect(Collectors.groupingBy(String::length));
		 System.out.println("Résultat : " + groupes);
	}

}
