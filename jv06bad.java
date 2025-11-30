public class JV06 {
    // ============================================================
    // 🧩 JV06 – NullPointerException
    // ============================================================
    public static void exampleJV06() {

        System.out.println("===== JV06_NullPointerException =====");

        // ERROR: name is not initialized → NullPointerException
        String name;
        System.out.println(name.length()); // ERROR: calling .length() on null
    }
}
