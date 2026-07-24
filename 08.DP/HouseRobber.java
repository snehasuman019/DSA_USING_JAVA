// arr[80,10,90,50,40,5,100]
// we cant rob the immidiate next house

public class HouseRobber {
    static int rob(int[] arr){
        int n = arr.length;
        int[] dp = new int[arr.length+1];
        dp[0] = 0;
        dp[1] = Math.max(dp[0], arr[0]);
        for(int i =2;i<=n;i++){
            dp[i] =Math.max(dp[i-1],dp[i-2]+arr[i-1]);
        }
        return dp[n];

    }
     public static void main(String[] args){
        int[] arr = {80,10,90,50,40,5,100};
        int res = rob(arr);
        System.out.println(res);
     }

}



