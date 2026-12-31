class Solution {
    public int minTime(int[] times) {
        // code here
        int res=0;
        Arrays.sort(times);
        int i=times.length-1;
        while(i>2){
            int time1=times[1]+times[0]+times[i]+times[1];
            int time2=times[0]+times[i]+times[i-1]+times[0];
            res+=Math.min(time1,time2);
            i-=2;
        }
        if(i==2){
            res+=times[0]+times[1]+times[2];
        }
        else if(i==1){
            res+=times[1];
        }
        else{
            res+=times[0];
        }
        return res;
        
    }
}