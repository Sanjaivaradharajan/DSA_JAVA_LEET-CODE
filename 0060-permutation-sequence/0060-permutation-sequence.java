import java.util.*;

class Solution {
    public String getPermutation(int n, int k) {

        List<Integer> list = new ArrayList<>();
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            list.add(i);
            fact *= i;
        }

        k--;

        StringBuilder result = new StringBuilder();

        for (int i = n; i >= 1; i--) {

            fact /= i;

            int index = k / fact;

            result.append(list.get(index));

            list.remove(index);

            k %= fact;
        }

        return result.toString();
    }
}