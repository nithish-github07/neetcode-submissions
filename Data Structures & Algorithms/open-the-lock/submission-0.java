class Solution {
    public int openLock(String[] deadends, String target) {
        if(target.equals("0000")) return 0;
        HashSet<String> dead = new HashSet<>();
        for(String str: deadends){
            dead.add(str);
        }
        if(dead.contains("0000")) return -1;

        Queue<int[]> q = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();
        q.offer(new int[4]);
        visited.add("0000");

        int res = 0;
        while(!q.isEmpty()){
            int n = q.size();
            for(int k=0; k<n; k++){
                int[] lock = q.poll();
                for(int i=0; i<4; i++){
                    int[] next = lock.clone();
                    next[i] = (next[i] + 1) % 10; /// Adding 1 with wraparound
                    StringBuilder sb = new StringBuilder();
                    for(int wheel: next){
                        sb.append(wheel);
                    }
                    String newLock = sb.toString();
                    if(newLock.equals(target)){
                        return res+1; 
                    }

                    if(!visited.contains(newLock) && !dead.contains(newLock)){
                        q.offer(next);
                        visited.add(newLock);
                    }

                    next = lock.clone();
                    next[i] = (next[i] + 9) % 10; // Subtracting 1 with wraparound
                    sb = new StringBuilder();
                    for(int wheel: next){
                        sb.append(wheel);
                    }
                    newLock = sb.toString();
                    if(newLock.equals(target)){
                        return res+1; 
                    }

                    if(!visited.contains(newLock) && !dead.contains(newLock)){
                        q.offer(next);
                        visited.add(newLock);
                    }
                }
            }
            res++;
        }

        return -1;
    }
}