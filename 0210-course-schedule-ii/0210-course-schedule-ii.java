class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for (int [] pre : prerequisites){
            int a = pre[0];
            int b = pre[1];
            adj.get(b).add(a);
            indegree[a]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i=0;i<numCourses;i++){
            if (indegree[i]==0){
                queue.offer(i);
            }
        }
        int [] result = new int [numCourses];
        int idx =0;
        while (!queue.isEmpty()){
            int courses = queue.poll();
            result[idx++] = courses;
            for (int next : adj.get(courses)){
                indegree[next]--;
                if (indegree[next] == 0){
                    queue.offer(next);
                }
            }
        }
        if (idx != numCourses) return new int[0];
        return result;
    }
}