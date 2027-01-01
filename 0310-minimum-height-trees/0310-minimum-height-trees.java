class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer> res = new ArrayList<>();

        if (n == 1) {
            res.add(0);
            return res;
        }
        if (n == 2) {
            res.add(0);
            res.add(1);
            return res;
        }

        int inDegree[] = new int[n];
        ArrayList<Integer> adj[] = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj[u].add(v);
            adj[v].add(u);
            inDegree[u]++;
            inDegree[v]++;
        }

        Queue<Integer> que = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 1) {
                que.add(i);
            }
        }

        int rem = n;

        while (rem > 2) {
            int size = que.size();

            for (int i = 0; i < size; i++) {
                int u = que.poll();

                for (int v: adj[u]) {
                    inDegree[v]--;

                    if (inDegree[v] == 1) {
                        que.add(v);
                    }
                }
            }

            rem -= size;
        }

        while (!que.isEmpty()) {
            res.add(que.poll());
        }

        return res;
    }
}