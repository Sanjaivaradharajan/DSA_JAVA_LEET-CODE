import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        int[] dist = new int[n + 1];
        boolean[] visited = new boolean[n + 1];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;

        for (int i = 1; i <= n; i++) {

            int min = Integer.MAX_VALUE;
            int node = -1;

            // Find nearest unvisited node
            for (int j = 1; j <= n; j++) {
                if (!visited[j] && dist[j] < min) {
                    min = dist[j];
                    node = j;
                }
            }

            if (node == -1) {
                break;
            }

            visited[node] = true;

            // Update neighbouring nodes
            for (int[] edge : times) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (u == node && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }

        int answer = 0;

        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            answer = Math.max(answer, dist[i]);
        }

        return answer;
    }
}