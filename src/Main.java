//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

void main() {
     // Create scanner
    // Ask user for birth month
    // If input is a valid integer read it
    // If month is between 1 and 12 display birth month
    // Otherwise display error message

    Scanner in = new Scanner(System.in);

    int month = 0;
    String trash = "";

    System.out.print("Enter your birth month (1-12): ");

    if (in.hasNextInt()) {
        month = in.nextInt();
        in.nextLine();

        if (month >= 1 && month <= 12) {
            System.out.println("Your birth month is: " + month);
        } else {
            System.out.println("You entered an incorect month value: " + month);
        }
    } else {
        trash = in.nextLine();
        System.out.println("Invalid input: " + trash);
    }
}
