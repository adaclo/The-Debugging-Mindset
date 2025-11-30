public class JV07Correcte {
    public static void main(String[] args) {
        // FIX: cast one operand to double
        int a = 5, b = 2;
        double average = (double) a / b;
        System.out.println("Correct average: " + average); // 2.5
}
}