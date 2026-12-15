class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        // code here
        boolean[] visited = new boolean[adj.size()];
               Queue<Integer> q = new LinkedList<>();

               q.add(0);
               visited[0] = true;

               int level = 0;

               while (!q.isEmpty()) {

                   int size = q.size();

                   for (int i = 0; i < size; i++) {

                       int node = q.poll();

                       // Target found
                       if (node == x) {
                           return level;
                       }

                       // Visit all adjacent vertices
                       for (int neighbor : adj.get(node)) {

                           if (!visited[neighbor]) {
                               visited[neighbor] = true;
                               q.add(neighbor);
                           }
                       }
                   }

                   level++;
               }

               return -1;
           }
}