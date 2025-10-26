package EX10;
import java.util.*;
import java.util.stream.*;

public class MainEX10 {

	public static void main(String[] args) {
       List<Integer> nombres = Arrays.asList(1, 2, 3);
        
        System.out.println("Liste d'origine : " + nombres);
        List<Integer> doubles = nombres.stream()
                .map(n -> n * 2)              
                .collect(Collectors.toList()); 
            System.out.println("Résultat : " + doubles);

	}

}
