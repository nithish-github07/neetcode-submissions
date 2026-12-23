class Solution {
    HashMap<Integer,ArrayList<Integer>> adj;
    boolean[][] table;
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        adj = new HashMap<>();
        table = new boolean[numCourses][numCourses];
        List<Boolean> res = new ArrayList<>();
        for(int[] edge: prerequisites){
            adj.computeIfAbsent(edge[0],k -> new ArrayList<>()).add(edge[1]);
        }
        for(int i=0; i<numCourses; i++){
            dfs(i,i);
        }

        for(int[] query: queries){
            if(table[query[0]][query[1]]){
                res.add(true);
            }
            else{
                res.add(false);
            }
        }

        return res;

        
    }
    public void dfs(int node, int src){
        if(adj.containsKey(node)){
            for(int nei: adj.get(node)){
                if(!table[src][nei]){
                    table[src][nei] = true;
                    dfs(nei,src);
                }
            }
        }
        
    }
}