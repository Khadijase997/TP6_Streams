package EX12;

import java.util.*;
import java.util.stream.*;

public class MainEX12 {

	public static void main(String[] args) {
		List<Integer> entiers = IntStream.rangeClosed(1, 10)  
	            .boxed() 
	            .collect(Collectors.toList());
	        
	        System.out.println("Résultat : " + entiers);
	}

}
