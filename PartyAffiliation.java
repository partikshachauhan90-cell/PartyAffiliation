import java.util.Scanner;

/**
 * Lab 05 - Task 3: Party Affiliation
 * D -> Democratic Donkey
 * R -> Republican Elephant
 * I -> Independent Person
 * Other -> Other
 * Uses cascaded if structure
 */
public class PartyAffiliation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter party letter (D/R/I/Other): ");
        String input = scanner.nextLine().trim().toUpperCase();

        if (input.equals("D")) {
            System.out.println("You get a Democratic Donkey.");
        } else if (input.equals("R")) {
            System.out.println("You get a Republican Elephant.");
        } else if (input.equals("I")) {
            System.out.println("You get an Independent Person.");
        } else {
            System.out.println("You get Other.");
        }

        scanner.close();
    }
}
