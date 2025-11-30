import java.util.Scanner;

public class jv03fix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String response;

        System.out.print("\nPlease say 'hello' to your chatbot: ");
        response = s.next();

        if (response.equalsIgnoreCase("hello")) {
            System.out.println("Hello human!");
        } else {
            System.out.println("You didn't say hello to chatbot :(");
        }
        s.close();
    }
}
