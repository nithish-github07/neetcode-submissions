class Solution {
    public int findJudge(int n, int[][] trust) {
        HashMap<Integer,HashSet<Integer>> adj = new HashMap<>();
        int chosen = -1;

        for(int[] edge: trust){
            adj.computeIfAbsent(edge[0],k -> new HashSet<>()).add(edge[1]);
        }

        // int count = 0;
        for(int node = 1; node <= n; node++){
            if(adj.get(node) == null){
                chosen = node;
                // count++;
                break;
            }
            // if(count == 2){
            //     return -1;
            // }
        
        }

        if(chosen == -1) return -1;

        for(int i=1; i<=n; i++){
            if(i == chosen) continue;
            if(adj.get(i) == null || !adj.get(i).contains(chosen)){
                return -1;
            }
        }

        return chosen;
    }
}