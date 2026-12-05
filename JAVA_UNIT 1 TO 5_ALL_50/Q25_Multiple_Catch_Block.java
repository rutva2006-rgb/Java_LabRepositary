public class Q25_Multiple_Catch_Block {
    public static void main(String[] args) {
        try {
            int[] a = { 1, 2 };
            System.out.println(a[5]);
            int n = Integer.parseInt("abc");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error");
        } catch (NumberFormatException e) {
            System.out.println("Number format error");
        } catch (Exception e) {
            System.out.println("Other error");
        }
    }
}
