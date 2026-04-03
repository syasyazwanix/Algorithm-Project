public class GreedyMCOP {

    public static void greedyMCOP(int[][] cost) {
        int n = cost.length;
        boolean[] visited = new boolean[n];
        int totalCost = 0;

        int current = 0;
        visited[current] = true;

        System.out.print("Greedy Route: " + current);

        for (int i = 0; i < n - 1; i++) {
            int next = -1;
            int minCost = Integer.MAX_VALUE;

            for (int j = 0; j < n; j++) {
                if (!visited[j] && cost[current][j] < minCost) {
                    minCost = cost[current][j];
                    next = j;
                }
            }

            visited[next] = true;
            System.out.print(" -> " + next);
            totalCost += minCost;
            current = next;
        }

        totalCost += cost[current][0];
        System.out.println(" -> 0");

        System.out.println("Total Cost: " + totalCost);
    }

    public static void main(String[] args) {
        int[][] cost = {
                {0, 10, 15, 20},
                {10, 0, 35, 25},
                {15, 35, 0, 30},
                {20, 25, 30, 0}
        };

        greedyMCOP(cost);
    }
}
