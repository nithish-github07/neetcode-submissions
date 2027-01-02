class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int a = 0, b = cost[n-1];
        for(int i = n-2; i>=0; i--){
            int temp = b;
            b = Math.min(cost[i]+a, cost[i]+b);
            a = temp;
        }

        return Math.min(a,b);
    }
}
