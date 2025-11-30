public class JV08Correcte {
    public static void main(String[] args) {
        
        int[] list1 = {1, 2, 3, 4, 5};
        int[] list2 = {3, 4, 5, 6, 7};
        
        //FIX: use a HashSet to improve speed to O(n)
        java.util.HashSet<Integer> set = new java.util.HashSet<>();
        for (int num : list2) {
            set.add(num);
        }

        for (int num : list1) {
            if (set.contains(num)) {
                System.out.println("Match: " + num);
            }
        }
    }
}
