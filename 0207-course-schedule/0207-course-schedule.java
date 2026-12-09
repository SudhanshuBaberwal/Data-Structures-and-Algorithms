class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer> [] graph = new ArrayList[numCourses];
        for (int i=0;i<numCourses;i++){
            graph[i] = new ArrayList<>();
        }
        int [] indegree = new int [numCourses];
        for (int [] p : prerequisites){
            int course = p[0];
            int prerequisite = p[1];
            graph[prerequisite].add(course);
            indegree[course]++;
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i=0;i<numCourses;i++){
            if (indegree[i] == 0){
                queue.offer(i);
            }
        }
        int completed = 0;
        while (!queue.isEmpty()){
            int node = queue.poll();
            completed++;
            for (int neighbour : graph[node]){
                indegree[neighbour]--;
                if (indegree[neighbour] == 0){
                    queue.offer(neighbour);
                }
            }
        }
        return completed == numCourses;
    }
}