package EX4;

import java.util.*;

public class MainEX4 {

	public static void main(String[] args) {
		
		List<Integer> nombres=Arrays.asList(1,2,3);
		System.out.println("Liste original:"+ nombres);
		 int sommeCarres = nombres.stream()
		            .map(n -> n * n)    
		            .reduce(0, Integer::sum);
		 System.out.println("Somme des carrés : " + sommeCarres);
		

	}

}
