
class Solution {

    static final int MOD = 1_000_000_007;

    class Pair {
        int v;
        long wt;

        Pair(int v, long wt) {
            this.v = v;
            this.wt = wt;
        }
    }

    public int countPaths(int n, int[][] roads) {

        List<List<Pair>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] road : roads) {
            adj.get(road[0]).add(new Pair(road[1], road[2]));
            adj.get(road[1]).add(new Pair(road[0], road[2]));
        }

        long[] dist = new long[n];
        int[] ways = new int[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<Pair> pq =
            new PriorityQueue<>((a, b) ->
                Long.compare(a.wt, b.wt));

        dist[0] = 0;
        ways[0] = 1;

        pq.offer(new Pair(0, 0));

        while (!pq.isEmpty()) {

            Pair curr = pq.poll();

            int u = curr.v;
            long d = curr.wt;

            if (d > dist[u]) continue;

            for (Pair edge : adj.get(u)) {

                int v = edge.v;
                long newDist = d + edge.wt;

                if (newDist < dist[v]) {

                    dist[v] = newDist;
                    ways[v] = ways[u];

                    pq.offer(new Pair(v, newDist));

                } else if (newDist == dist[v]) {

                    ways[v] = (int)(
                        (ways[v] + (long) ways[u]) % MOD
                    );
                }
            }
        }

        return ways[n - 1];
    }
}
