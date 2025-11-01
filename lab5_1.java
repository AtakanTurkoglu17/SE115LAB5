public class lab5_1 {
    public static int factorial(int c) {
        if (c == 0) {
            return 1;
        } else {
            return c* factorial(c-1);

        }


    }
    public static void main(String[] args) {
        System.out.println(factorial(5));


    }
}
