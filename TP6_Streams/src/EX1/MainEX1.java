package EX1;

import java.util.*;

public class MainEX1 {

	public static void main(String[] args) {
		List<Integer> nombres = Arrays.asList(1, 2, 3, 4, 5, 6);
		System.out.println("Liste d'origine : " + nombres);
        System.out.print("Nombres pairs : ");
        nombres.stream()
        .filter(n -> n % 2 == 0)  
        .forEach(n -> System.out.print(n + " "));
	}

}
