import java.util.Scanner;

//scanner is for user input

/*  if you encounter a probleme with the input
    just put
    scanner.nextLine
    between the user input
*/

// without the local import the double input doesnt red . instead it red ,

public class Main {

    public static void main (String[] args) {

        //MAD LIBS GAME

        Scanner scanner = new Scanner(System.in);

        String adjective1;
        String noun1;
        String adjective2;
        String verb1;
        String adjective3;

        System.out.print("Enter an adjective : ");
        adjective1 = scanner.nextLine();
        System.out.print("Enter an noun : ");
        noun1 = scanner.nextLine();
        System.out.println("Enter an adjective : ");
        adjective2 = scanner.nextLine();
        System.out.println("Enter an verb : ");
        verb1 = scanner.nextLine();
        System.out.println("Enter an adjective : ");
        adjective3 = scanner.nextLine();

        System.out.println("\nToday i went to a " +adjective1+ " zoo");
        System.out.println("In an exhebit, i saw a "+noun1+ ".");
        System.out.println(noun1+ " was "+ adjective2+ " and "+verb1+ "!");
        System.out.println("I was "+ adjective3+ "!");

        scanner.close();
    }

}
