class Solution {
    public int minSubsets(int[] arr) {
        // code here
        HashMap<Integer,Integer> map=new HashMap<>();
        int max=1;
        for(int ele:arr){
            map.put(ele,map.getOrDefault(ele,0)+1);
            max=Math.max(max,map.get(ele));
        }
        return max;
    }
}