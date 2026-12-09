class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int res = 0;
        int tg = 0;
        int tc = 0;
        for (int i = 0; i < n ; i++) {
            tg = tg + gas[i];
            tc = tc + cost[i];
        }
        if (tc > tg) return -1;
        int ans = 0;
        for (int i = 0; i < n ; i++) {
            res = res + gas[i]-cost[i];
            if (res < 0  ) {
                res = 0;
                ans = i+1;
            }
        }
        return ans;
    }
}
