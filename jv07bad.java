public class JV07 {
    public static void main(String[] args) {
        //ERROR: integer division loses decimals (5 / 2 = 2)
        int a = 5, b = 2;
        double average = a / b;  // ERROR: integer division
        System.out.println("Average: " + average); // Prints 2.0 (wrong)
    }
}
