class Solution {
    public int maximumWealth(int[][] accounts) {
        int m = accounts.length ;
        int n = accounts[0].length ;
        int maxwealth=0; 
        for ( int i = 0; i< m; i++)
        { int sum =0;
            for ( int j=0; j<n ;j++)
            {
                 sum = sum+ accounts[i][j];
                  
            }
            maxwealth = Math.max(sum, maxwealth);
        }
        return maxwealth;
    }
}