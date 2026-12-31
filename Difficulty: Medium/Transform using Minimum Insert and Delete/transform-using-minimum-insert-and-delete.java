class Solution {
    int solve(int i,int j,int cnt,String s1,String s2,int[][]dp){
        if(i>=s1.length()||j>=s2.length()){
            return 0;
        }
        if(s1.charAt(i)==s2.charAt(j)){
            return cnt+solve(i+1,j+1,cnt,s1,s2,dp);
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        else{
            return dp[i][j]=Math.max(solve(i+1,j,cnt,s1,s2,dp),solve(i,j+1,cnt,s1,s2,dp));
        }
    }
    public int minOperations(String s1, String s2) {
        int n=s2.length();
        int m=s1.length();
        int[][]dp=new int[m][n];
        for(int i[]:dp){
            java.util.Arrays.fill(i,-1);
        }
        int common=solve(0,0,1,s1,s2,dp);
        return (m+n)-(2*common);
    }
}