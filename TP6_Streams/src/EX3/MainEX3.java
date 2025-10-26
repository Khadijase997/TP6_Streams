package EX3;

import java.util.*;

public class MainEX3 {

	public static void main(String[] args) {
		 List<Integer> nombres = Arrays.asList(3, 7, 2, 9, 4);
		 System.out.println("Liste : " + nombres);
		 Optional<Integer> max = nombres.stream()
		            .max((a, b) -> a.compareTo(b));
		 System.out.println("Maximum : " + max.get());
	}

}
