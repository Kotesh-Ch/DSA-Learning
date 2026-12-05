class Solution {
    int MOD = 1_000_000_007;
    public int xorAfterQueries(int[] nums, int[][] queries) {
        int n = queries.length;
        for(int i = 0; i < n; i++) {
            int idx = queries[i][0];
            int ri = queries[i][1];
            int ki = queries[i][2];
            int vi = queries[i][3];

            while(idx <= ri) {
                nums[idx] = (int)(((long)nums[idx] * vi) % MOD);
                idx += ki;
            }
        }
        int xor = 0;
        
        for(int j = 0; j < nums.length; j++) {
            xor ^= nums[j];
        }
        return xor;
    }
}