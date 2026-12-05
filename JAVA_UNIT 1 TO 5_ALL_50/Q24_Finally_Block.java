public class Q24_Finally_Block {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try");
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            System.out.println("Finally always runs");
        }
    }
}
