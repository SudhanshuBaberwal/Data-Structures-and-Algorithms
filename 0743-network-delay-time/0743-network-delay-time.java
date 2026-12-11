class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }   
        for (int [] time : times){
            int u = time[0];
            int v = time[1];
            int t = time[2];
            adj.get(u).add(new int []{v,t});
        }

        int [] dist = new int [n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[1],b[1]));

        dist[k] = 0;
        pq.offer(new int []{k,0});
        while(!pq.isEmpty()){
            int [] current = pq.poll();
            int node = current[0];
            int distance = current[1];
            if (distance > dist[node]) continue;
            for (int [] next : adj.get(node)){
                int neighbour = next[0];
                int weight = next[1];
                int newDistance = weight + distance;
                if (newDistance < dist[neighbour]){
                    dist[neighbour] = newDistance;
                    pq.offer(new int []{neighbour,newDistance});
                }
            }
        }
        int ans = -1;
        for (int i=1;i<=n;i++){
            if (dist[i] == Integer.MAX_VALUE){
                return -1;
            }
            ans = Math.max(ans,dist[i]);
        }
        return ans;
    }
}