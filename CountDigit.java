public class CountDigit {
    public static int countDigit(int n) {
        int count = 0;
        n = Math.abs(n);
        while (n != 0) {
            n /= 10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        IO.print(countDigit(0));
    }
}
