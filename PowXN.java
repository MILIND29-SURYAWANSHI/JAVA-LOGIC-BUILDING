class Solution {
    public double myPow(double x, int n) {
        long N = n;

        // If power is negative, take reciprocal
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }

        double result = 1;

        while (N > 0) {
            // If power is odd, multiply result by x
            if (N % 2 == 1) {
                result = result * x;
            }

            // Square x and reduce the power
            x = x * x;
            N = N / 2;
        }

        return result;
    }
}
