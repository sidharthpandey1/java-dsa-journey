class Solution {
    public int tribonacci(int n) {
        // if(n==0) return 0;
        // if(n==1 || n==2) return 1;
        // int a=0;
        // int b=1;
        // int c=1;
        // for(int i=3;i<=n;i++){
        //     int d=a+b+c;
        //     a=b;
        //     b=c;
        //     c=d;
        // }
        // return c; 
        //int[] dp=new int[n+1];
        //Arrays.fill(dp,-1);
        //return tribo(n,dp);
        if(n==0) return 0;
        if(n==1 || n==2) return 1;
        int[] dp=new int[n+1];
        dp[0]=0;
        dp[1]=1;
        dp[2]=1;
        for(int i=3;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2]+dp[i-3];
        }
        return dp[n];
    }
    // public int tribo(int n,int[] dp){
    //     if(n==0) return 0;
    //     if(n==1 || n==2) return 1;
    //     if(dp[n]!=-1) return dp[n];
    //     return dp[n]=tribo(n-1,dp)+tribo(n-2,dp)+tribo(n-3,dp);
    // }

}