class Solution {
    HashMap<String,List<String[]>> adj;
    double[] res;
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        adj = new HashMap<>();
        
        for(int i=0; i<equations.size(); i++){
            adj.computeIfAbsent(equations.get(i).get(0), k-> new ArrayList<>()).add(new String[]{equations.get(i).get(1), String.valueOf(values[i])});
            adj.computeIfAbsent(equations.get(i).get(1), k-> new ArrayList<>()).add(new String[]{equations.get(i).get(0), String.valueOf(1/values[i])});
        }

        res = new double[queries.size()];
        int k = 0;
        for(List<String> query: queries){
            if(!adj.containsKey(query.get(0)) || !adj.containsKey(query.get(1))){
                res[k++] = -1;
                continue;
            }
            res[k++] = dfs(query.get(0),query.get(1),new HashSet<>());
            
        }

        return res;

    }

    public double dfs(String node, String end, HashSet<String> visited){
        if(node.equals(end)){
            return 1;
        }
        for(String[] nei: adj.get(node)){
            if(!visited.contains(nei[0])){
                visited.add(nei[0]);
                double res = Double.parseDouble(nei[1]) * dfs(nei[0],end,visited);
                if(res >= 0){
                    return res;
                }
                else{
                    visited.remove(nei[0]);
                }
            }
        }

        return -1;
    }
}