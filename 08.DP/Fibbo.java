import java.util.*;
class Fibbo {
    static int fibo(int n){
        if(n==1) return 0;
        if(n==2) return 1;
        return fibo(n-1) + fibo(n-2);
    }

    // Memoisation

    static int fibomemo(int n, int[] dp){
        if(n==1) return 0;
        if(n==2) return 1;
        if(dp[n]!=0)return dp[n];
        dp[n] = fibomemo(n-1, dp) + fibomemo(n-2, dp);
        return dp[n];
    }
//Tabulation
    static int fibotab(int n){
        int[] dp=new int[n+1];
        dp[1] = 0;
        dp[2] = 1;
        for(int i = 3;i<=n;i++){
            dp[i] = dp[i-1]+dp[i-2];

        }
        return dp[n];
    }
    public static void main(String args[]){
        // int res = fibo(5);
        int res = fibomemo(5, new int[6]);
        int a = fibotab(5); 
        System.out.println(res);
        System.out.println(a);
    }
}
