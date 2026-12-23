class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        // code here
        int res[]=new int[n];
        for(int ele[]:intervals){
            res[ele[0]]+=ele[2];
            
            if(ele[1]+1<n){
                res[ele[1]+1]-=ele[2];
            }
        }
        for(int i=1;i<n;i++){
            res[i]+=res[i-1];
        }
        return res;
        
    }
}