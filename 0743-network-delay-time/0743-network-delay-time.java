class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] t : times){
            int u = t[0] - 1;
            int v = t[1] - 1;
            int wt = t[2];

            adj.get(u).add(new int[]{v, wt});
        }

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        int src = k - 1;

        dist[src] = 0;
        pq.add(new int[]{0, src});

        while(!pq.isEmpty()){
            int[] p = pq.poll();

            int d = p[0];
            int node = p[1];

            if(d > dist[node]){
                continue;
            }

            for(int[] edge : adj.get(node)){

                int neigh = edge[0];
                int wt = edge[1];

                if(d + wt < dist[neigh]){
                    dist[neigh] = d + wt;
                    pq.add(new int[]{d + wt, neigh});
                }
            }
        }
        int ans = 0;

        for(int i = 0; i < n; i++){
            if(dist[i] == Integer.MAX_VALUE){
                return -1;
            }
            ans = Math.max(ans, dist[i]);
        }
        return ans;
    }
}
