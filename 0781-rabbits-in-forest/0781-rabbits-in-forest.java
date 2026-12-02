import java.util.*;

class Solution {
    public int numRabbits(int[] answers) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : answers) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int total = 0;

        for (int key : map.keySet()) {
            int groupSize = key + 1;
            int count = map.get(key);

            int groups = (count + groupSize - 1) / groupSize;

            total += groups * groupSize;
        }

        return total;
    }
}