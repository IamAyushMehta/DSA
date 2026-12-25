/**
 * CountOddDigit
 */
public class CountOddDigit {
    public static int countOddDigit(int n) {
        int count = 0;
        n = Math.abs(n);
        while (n != 0) {
            int rem = n % 10;
            if (rem % 2 != 0) {
                n /= 10;
                count++;
            } else {
                n /= 10;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        IO.print(countOddDigit(15));
    }
}