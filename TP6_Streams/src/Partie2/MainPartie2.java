package Partie2;

import java.util.*;
import java.util.stream.*;

public class MainPartie2 {
    
    // Données fournies
    static List<String> names = Arrays.asList("Ahmed", "Brahim", "Chaimae", "Badr", "Said", "Amina");
    static List<Integer> numbers = Arrays.asList(3, 5, 7, 10, 15, 20, 25, 30, 35, 40);
    
    public static void main(String[] args) {
     
        manipulationStrings();
        manipulationNombres();
        combinaison();
    }
    
    public static void manipulationStrings() {
       
        System.out.println("PARTIE 1 : MANIPULATION DES CHAÎNES ");

        
        question1_filtrerNomsAvecA();
        question2_convertirEnMajuscules();
        question3_premierNomLong();
        question4_grouperParLongueur();
        question5_concatenerNoms();
    }
   
    public static void question1_filtrerNomsAvecA() {
        System.out.println("1. Noms commençant par 'A' :");
        
        names.stream()
            .filter(nom -> nom.startsWith("A"))  
            .forEach(System.out::println); 
        
        System.out.println();
    }
    
    public static void question2_convertirEnMajuscules() {
        System.out.println("2. Noms en majuscules :");
        
        List<String> nomsMajuscules = names.stream()
        		
            .map(String::toUpperCase)  
            .collect(Collectors.toList()); 
        
        System.out.println(nomsMajuscules);
        System.out.println();
    }
    
    public static void question3_premierNomLong() {
        System.out.println("3. Premier nom avec plus de 5 caractères :");
        
        Optional<String> premierLong = names.stream()
            .filter(nom -> nom.length() > 5) 
            .findFirst();  
        
        System.out.println(premierLong.orElse("Aucun nom trouvé"));
        System.out.println();
    }
    
    public static void question4_grouperParLongueur() {
        System.out.println("4. Noms regroupés par longueur :");
        
        Map<Integer, List<String>> groupes = names.stream()
            .collect(Collectors.groupingBy(String::length)); 
        
        groupes.forEach((longueur, liste) -> 
            System.out.println("  Longueur " + longueur + " : " + liste)
        );
        System.out.println();
    }
    
    public static void question5_concatenerNoms() {
        System.out.println("5. Tous les noms concaténés (séparés par virgule) :");
        
        String concatenation = names.stream()
            .collect(Collectors.joining(",")); 
        
        System.out.println(concatenation);
        System.out.println();
    }
    
    
    public static void manipulationNombres() {
        System.out.println(" PARTIE 2 : MANIPULATION DES NOMBRES ");
   
        
        question1_filtrerPairs();
        question2_somme();
        question3_maximum();
        question4_moyenneSup10();
        question5_produit();
    }
    
    public static void question1_filtrerPairs() {
        System.out.println("1. Nombres pairs :");
        
        List<Integer> pairs = numbers.stream()
            .filter(n -> n % 2 == 0)  
            .collect(Collectors.toList());
        
        System.out.println(pairs);
        System.out.println();
    }
    
    
    public static void question2_somme() {
        System.out.println("2. Somme de tous les nombres :");
        
        int somme = numbers.stream()
            .reduce(0, Integer::sum);  
        
        System.out.println("Somme = " + somme);
        System.out.println();
    }
    
   
    public static void question3_maximum() {
        System.out.println("3. Nombre maximum :");
        
        Optional<Integer> max = numbers.stream()
            .max(Integer::compareTo);  
        
        System.out.println("Maximum = " + max.orElse(0));
        System.out.println();
    }
    
   
    public static void question4_moyenneSup10() {
        System.out.println("4. Moyenne des nombres supérieurs à 10 :");
        
        OptionalDouble moyenne = numbers.stream()
            .filter(n -> n > 10)  
            .mapToInt(Integer::intValue)  
            .average();  
        
        System.out.println("Moyenne = " + moyenne.orElse(0.0));
        System.out.println();
    }
    
  
    public static void question5_produit() {
        System.out.println("5. Produit de tous les nombres :");
        
        int produit = numbers.stream()
            .reduce(1, (a, b) -> a * b);  
        
        System.out.println("Produit = " + produit);
        System.out.println();
    }
    
    public static void combinaison() {
        System.out.println(" PARTIE 3 : COMBINAISON ");
   
        associerNomsNombres();
    }
    
    public static void associerNomsNombres() {
        System.out.println("1. Association (nom, nombre) :");
        
        
        System.out.println("Sous forme de Map :");
        Map<String, Integer> associations = IntStream.range(0, Math.min(names.size(), numbers.size()))
            .boxed()
            .collect(Collectors.toMap(
                i -> names.get(i),     
                i -> numbers.get(i)   
            ));
        
        associations.forEach((nom, nombre) -> 
            System.out.println("  " + nom + " -> " + nombre)
        );
    }
}