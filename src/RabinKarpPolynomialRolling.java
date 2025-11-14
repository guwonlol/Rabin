import java.util.ArrayList;
import java.util.List;

public class RabinKarpPolynomialRolling {

    private static final long MOD = 1_000_000_007L;
    private static final long BASE = 911382323L;

    public static List<Integer> rabinKarp(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        List<Integer> result = new ArrayList<>();

        if (m == 0 || m > n) return result;

        long[] pPow = new long[n];
        pPow[0] = 1;
        for (int i = 1; i < n; i++) {
            pPow[i] = (pPow[i - 1] * BASE) % MOD;
        }

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = (prefix[i] + (text.charAt(i) + 1) * pPow[i]) % MOD;
        }

        long patternHash = 0;
        for (int i = 0; i < m; i++) {
            patternHash = (patternHash + (pattern.charAt(i) + 1) * pPow[i]) % MOD;
        }

        for (int i = 0; i + m <= n; i++) {
            long currentHash = (prefix[i + m] - prefix[i] + MOD) % MOD;
            long expectedHash = (patternHash * pPow[i]) % MOD;

            if (currentHash == expectedHash) {
                if (text.regionMatches(i, pattern, 0, m)) {
                    result.add(i);
                }
            }
        }

        return result;
    }
}
