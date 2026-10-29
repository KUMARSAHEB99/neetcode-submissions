class Solution {
    public int jump(int[] nums) {
        int curmax=0,max=0,count=0;
        for(int i=0;i<nums.length;i++){
            if(i>curmax){
                count++;
                curmax=max;
            }
            max=Math.max(max,i+nums[i]);
        }
        return count;
    }
}
