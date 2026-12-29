class Solution {
    List<List<String>> res;
    HashMap<String,ArrayList<String>> adj;
    HashSet<String> visited;
    HashMap<String,String> names;
    
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        names = new HashMap<>();
        adj = new HashMap<>();
        res = new ArrayList<>();

        for(List<String> acc: accounts){
            names.put(acc.get(1),acc.get(0));
            adj.computeIfAbsent(acc.get(1),k -> new ArrayList<>());
            for(int i=2; i<acc.size(); i++){
                names.put(acc.get(i),acc.get(0));
                adj.get(acc.get(1)).add(acc.get(i));
                adj.computeIfAbsent(acc.get(i),k -> new ArrayList<>()).add(acc.get(1));
            }
        }

        visited = new HashSet<>();
        ArrayList<String> connected;

        for(String email: adj.keySet()){
            if(!visited.contains(email)){
                connected = new ArrayList<>();
                dfs(email,connected);
                Collections.sort(connected);

                ArrayList<String> toAppend = new ArrayList<>();
                toAppend.add(names.get(email));
                toAppend.addAll(connected);
                res.add(toAppend);
            }
            
        }

        return res;
    }

    public void dfs(String email, List<String> connected){
        if(visited.contains(email)){
            return;
        }

        visited.add(email);
        connected.add(email);

        for(String nei: adj.get(email)){
            dfs(nei,connected);
        }
    }
}