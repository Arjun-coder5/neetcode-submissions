class Solution {
    public int subsetXORSum(int[] nums) {
      return   backTrack(nums,0,0);
    }
    public int backTrack(int[] nums,int sum,int i){
        if(i==nums.length){
            return sum;
        }
      int include =  backTrack(nums,sum^nums[i],i+1);
     int exclude =   backTrack(nums,sum,i+1);
       return include+exclude;
    }
}