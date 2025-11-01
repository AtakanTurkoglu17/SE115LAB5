public class lab5_3 {
    public static int power(long base, int exp) {
        if (exp == 0) {
            return 1;
        } else if (exp > 0) {
            return (int) (base * power(base, exp -1));
        } else {
            return 1;
        }
    }
    public static void main(String[] args) {
        System.out.println(power(3,4));
    }
}
