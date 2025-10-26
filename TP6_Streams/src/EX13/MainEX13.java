package EX13;
import java.util.*;
import java.util.stream.*;
public class MainEX13 {

	public static void main(String[] args) {
		List<String> fruits = Arrays.asList("banana", "apple", "cherry");
		List<String> tries = fruits.stream()
	            .sorted()  
	            .collect(Collectors.toList());
	        
	        System.out.println("Résultat : " + tries);
	}

}
