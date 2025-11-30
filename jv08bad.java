public class JV08 {
    public static void main(String[] args) {

        int[] list1 = {1, 2, 3, 4, 5};
        int[] list2 = {3, 4, 5, 6, 7};


        //ERROR: nested loops → O(n²) performance problem
        for (int i = 0; i < list1.length; i++) {
            for (int j = 0; j < list2.length; j++) {
                if (list1[i] == list2[j]) {
                    System.out.println("Match: " + list1[i]);
                }
            }
        }
    }
}
