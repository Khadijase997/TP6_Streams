package EX8;

import java.util.*;

public class MainEX8 {

	public static void main(String[] args) {
		 List<Integer> nombres = Arrays.asList(10, 20, 30, 40);
	        int seuil = 25;
	        System.out.println("Liste : " + nombres);
	        System.out.println("Seuil : " + seuil);
	        long count = nombres.stream()
	                .filter(n -> n > seuil)  
	                .count();
	        System.out.println("Résultat : " + count + " nombres sont supérieurs à " + seuil);
	}

}
