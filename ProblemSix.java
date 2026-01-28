public class ProblemSix {
    public static void main(String[] args) throws Exception {
        int n = 123456789;
        int m = 0;
        while (n != 0) {
            m = (10 * m) + (n % 10 );
            n = n / 10;
        }
    }
}

/* n % 10 gets the last digit of n,
m = 10*m + digit shifts digits left and appends the new one
n = n/10  removes the last digit from n
starts with n = 123456789 m = 0
ends with m = 987654321 and n = 0
so final result is m = 987654321 and n = 0
*/