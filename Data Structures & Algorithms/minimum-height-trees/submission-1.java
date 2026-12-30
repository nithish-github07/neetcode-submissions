class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(n==1) return new ArrayList<>(Arrays.asList(0));
        HashMap<Integer,List<Integer>> adj = new HashMap<>();
        List<Integer> res = new ArrayList<>();
        int[] deg = new int[n];
        int rem = n;
        for(int[] edge: edges){
            adj.computeIfAbsent(edge[0], k->new ArrayList<>()).add(edge[1]);
            adj.computeIfAbsent(edge[1], k->new ArrayList<>()).add(edge[0]);
        }

        Queue<Integer> q = new LinkedList<>();
        for(int v: adj.keySet()){
            deg[v] = adj.get(v).size();
            if(deg[v] == 1){
                q.offer(v);
            }
        }

        while(rem > 2){
            int size = q.size();
            for(int k=0; k<size; k++){
                int node = q.poll();
                deg[node] = 0;
                for(int nei: adj.get(node)){
                    if(deg[nei] > 0){
                        deg[nei]--;
                        if(deg[nei] == 1){
                            q.offer(nei);
                        }
                    }
                }
            }

            rem -= size;
        }

        while(!q.isEmpty()){
            res.add(q.poll());
        }

        return res;
    }
}