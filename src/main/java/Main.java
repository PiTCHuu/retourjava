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

        //calculate area of a rectangle

        double width = 0;
        double height = 0;
        double area = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the width: ");
        width = scanner.nextDouble();

        System.out.print("Enter the height: ");
        height = scanner.nextDouble();

        area = width * height;
        System.out.println("The area is: " + area +" cm²");

        scanner.close();
    }

}
