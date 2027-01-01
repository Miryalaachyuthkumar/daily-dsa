class Solution {
    public boolean checkGoodInteger(int n) {
        int digs = 0;
        int x = n;
        int h = n;
        while(x>0)
        {
            digs+=x%10;
            x/=10;
        }
        int sqsum = 0;
        while(h>0)
        {
            int m = h%10;
            sqsum += m*m;
            h/=10;
        }

        return sqsum-digs >= 50 ? true : false;


    }
}