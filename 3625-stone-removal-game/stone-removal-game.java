class Solution {
    public boolean canAliceWin(int n) {
        int take = 10;
        int i = 0;
        while(n >= take) {
            n -= take;
            take--;
            i++;
        }

        return i % 2 == 1;
    }
}