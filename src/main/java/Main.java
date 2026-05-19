import java.util.Scanner;

//scanner is for user input

/*  if you encounter a probleme with the input
    just put
    scanner.nextLine
    between the user input
*/
public class Main {

    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        // .next dont read space
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        // for double nextDouble
        int age = scanner.nextInt();

        System.out.println("Hello, " + name);
        System.out.println("Your are " + age + " years old.");

        //always close the scanner
        scanner.close();
    }

}
