import java.util.Scanner;

public class input {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in); //The most common way to get user input in Java is to use the Scanner class from the java.util package.

        System.out.println("");

        int age = s.nextInt();

        System.out.println("My age: "+ age);

    }

}
