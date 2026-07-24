public class ClimbingStairs {
    static int waysmemo(int n,int[] dp){
        if(n<=1)return 1;

        if(dp[n]!=0)return dp[n];
        dp[n] = waysmemo(n-1, dp)+ waysmemo(n-2, dp);
        return dp[n];
    }
    static int waystab(int n){
        int[] dp = new int[n+1];
        dp[0] =1;
        dp[1] = 1;
        for(int i = 2;i<=n;i++){
            dp[i] = dp[i-1]+dp[i-2];
        }
        return dp[n];

    }


    public static void main(String[] args){
        int n =7;
        int res = waysmemo(n, new int[n+1]);
        System.out.println(res);
        int a = waystab(n);
        System.out.println(a);
    }
}
