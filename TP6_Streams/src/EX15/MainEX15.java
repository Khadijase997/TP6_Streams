package EX15;

import java.util.*;


public class MainEX15 {

	public static void main(String[] args) {
List<Integer> nombres = Arrays.asList(1, 2, 3, 4);
        
        int produit = nombres.stream()
            .reduce(1, (a, b) -> a * b);  
        
        System.out.println("Résultat : " + produit);

	}

}
