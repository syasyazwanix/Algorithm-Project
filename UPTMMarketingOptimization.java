
public class UPTMMarketingOptimization
{
        public static String dynamicProgrammingMCOP(int[][] dist) {
            int n = dist.length;
            int VISITED_ALL = (1 << n) - 1;

            int[][] memo = new int[n][1 << n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < (1 << n); j++) {
                memo[i][j] = -1;
            }
        }

        int cost = dpHelper(0, 1, dist, memo, VISITED_ALL);

        return "Dynamic Programming Minimum Cost: " + cost;
    }

        private static int dpHelper(int pos, int mask, int[][] dist, int[][] memo, int VISITED_ALL) {

            if (mask == VISITED_ALL) {
                return dist[pos][0];
        }

            if (memo[pos][mask] != -1) {
                return memo[pos][mask];
        }

        int ans = Integer.MAX_VALUE;

        for (int city = 0; city < dist.length; city++) {

            if ((mask & (1 << city)) == 0) {

                int newAns = dist[pos][city] +
                        dpHelper(city, mask | (1 << city), dist, memo, VISITED_ALL);

                ans = Math.min(ans, newAns);
            }
        }

        memo[pos][mask] = ans;

        return ans;
    }
    
        static int minCost = Integer.MAX_VALUE;

    public static String backtrackingMCOP(int[][] dist) {

        boolean[] visited = new boolean[dist.length];

        visited[0] = true;

        mcopBacktracking(0, dist, visited, dist.length, 1, 0);

        return "Backtracking Minimum Cost: " + minCost;
    }

    private static void mcopBacktracking(int pos, int[][] dist,
                                     boolean[] visited, int n,
                                     int count, int cost) {

        if (count == n && dist[pos][0] > 0) {
            minCost = Math.min(minCost, cost + dist[pos][0]);
            return;
        }

        for (int i = 0; i < n; i++) {

            if (!visited[i] && dist[pos][i] > 0) {

                visited[i] = true;

                mcopBacktracking(i, dist, visited, n,
                    count + 1,
                    cost + dist[pos][i]);

                visited[i] = false;
            }
        }
    }

        public static void main(String[] args) {

        int[][] costMatrix = {
            {0, 15, 25, 35},
            {15, 0, 30, 28},
            {25, 30, 0, 20},
            {35, 28, 20, 0}
        };

        System.out.println(dynamicProgrammingMCOP(costMatrix));

        minCost = Integer.MAX_VALUE;

        System.out.println(backtrackingMCOP(costMatrix));
    }
}
