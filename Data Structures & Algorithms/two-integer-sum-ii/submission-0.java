class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int a=0,b=numbers.length-1;
        int[]ans=new int[2];
        while(a<b){
            int num=numbers[a]+numbers[b];
            if(num==target){
                ans[0]=a+1;
                ans[1]=b+1;
            }
            if(num>target){
                b--;
            }else{
                a++;
            }
        }
        return ans;
    }
}
