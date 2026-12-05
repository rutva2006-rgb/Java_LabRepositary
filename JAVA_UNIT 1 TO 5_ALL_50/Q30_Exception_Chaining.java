public class Q30_Exception_Chaining {
    public static void main(String[] args) {
        try {
            try {
                throw new NumberFormatException("Bad number");
            } catch (NumberFormatException e) {
                throw new IllegalStateException("Processing failed", e);
            }
        } catch (IllegalStateException e) {
            System.out.println(e);
            System.out.println("Cause: " + e.getCause());
        }
    }
}
