import java.util.Scanner;

public class jv02fix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String textToPrint;
        do {
            System.out.print("\nEnter text to print it (finish to close the program) ");
            textToPrint = s.next();
            System.out.printf("Your text: %s\n",textToPrint);
        } while (!textToPrint.equalsIgnoreCase("finish"));
        System.out.println("\nClosing program...");
        s.close();
    }
}
