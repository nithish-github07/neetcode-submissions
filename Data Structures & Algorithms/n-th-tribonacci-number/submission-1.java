class Solution {
    public int tribonacci(int n) {
        int a = 0, b = 1, c = 1;
        if(n <= 1) return n;
        if(n == 2) return 1; 
        for(int i=3; i<=n; i++){
            int temp1 = c;
            int temp2 = b;
            c = a + b + c;
            b = temp1;
            a = temp2;
        }

        return c;
    }
}