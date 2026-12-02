
import java.util.*;

class Solution {
    public List<String> simplifiedFractions(int n) {

        List<String> result = new ArrayList<>();

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j < i; j++) {

                if (gcd(i, j) == 1) {
                    result.add(j + "/" + i);
                }
            }
        }

        return result;
    }

    public int gcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
