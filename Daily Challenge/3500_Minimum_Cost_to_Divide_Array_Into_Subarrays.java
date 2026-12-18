import java.math.BigInteger;
import java.util.Arrays;

class Solution {

    private boolean isRedundant(long m1, long b1,
                                long m2, long b2,
                                long m3, long b3) {

        BigInteger left = BigInteger.valueOf(b2 - b1)
                .multiply(BigInteger.valueOf(m2 - m3));

        BigInteger right = BigInteger.valueOf(b3 - b2)
                .multiply(BigInteger.valueOf(m1 - m2));

        return left.compareTo(right) >= 0;
    }

    private long query(long m, long b, long x) {
        return m * x + b;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int j = 1; j <= n; j++) {
            long[] curr = new long[n + 1];
            Arrays.fill(curr, INF);

            long[] slopes = new long[n + 1];
            long[] intercepts = new long[n + 1];

            int head = 0;
            int tail = 0;

            for (int i = j; i <= n; i++) {

                int l = i - 1;

                if (prev[l] != INF) {
                    long newSlope = -prefixCost[l];
                    long newIntercept = prev[l];

                    while (tail - head >= 2 &&
                            isRedundant(
                                    slopes[tail - 2], intercepts[tail - 2],
                                    slopes[tail - 1], intercepts[tail - 1],
                                    newSlope, newIntercept
                            )) {
                        tail--;
                    }

                    slopes[tail] = newSlope;
                    intercepts[tail] = newIntercept;
                    tail++;
                }

                long x = prefixNums[i] + (long) k * j;

                while (head + 1 < tail &&
                        query(slopes[head + 1], intercepts[head + 1], x)
                                <= query(slopes[head], intercepts[head], x)) {
                    head++;
                }

                if (head < tail) {
                    curr[i] = x * prefixCost[i]
                            + query(slopes[head], intercepts[head], x);
                }
            }

            answer = Math.min(answer, curr[n]);
            prev = curr;
        }

        return answer;
    }
}