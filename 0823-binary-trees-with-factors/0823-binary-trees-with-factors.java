
import java.util.*;

class Solution {
    public int numFactoredBinaryTrees(int[] arr) {

        int mod = 1000000007;

        Arrays.sort(arr);

        int n = arr.length;

        Map<Integer, Long> dp = new HashMap<>();

        long ans = 0;

        for (int i = 0; i < n; i++) {

            long count = 1;

            for (int j = 0; j < i; j++) {

                if (arr[i] % arr[j] == 0) {

                    int right = arr[i] / arr[j];

                    if (dp.containsKey(right)) {

                        count += dp.get(arr[j]) * dp.get(right);
                        count %= mod;
                    }
                }
            }

            dp.put(arr[i], count);

            ans = (ans + count) % mod;
        }

        return (int) ans;
    }
}
