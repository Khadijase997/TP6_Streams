package EX11;
import java.util.*;
import java.util.stream.*;

public class MainEX11 {

	public static void main(String[] args) {
		String phrase = "hello world hello streams";
		System.out.println(phrase);
		List<String> motsUniques = Arrays.stream(phrase.split(" "))
	            .distinct()  
	            .sorted()  
	            .collect(Collectors.toList());
	        
	        System.out.println("Résultat : " + motsUniques);

	}

}
