class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        back(nums,result,new ArrayList<>(),0);
        return result;
    }
    public void back(int[] nums,List<List<Integer>> result,List<Integer> curr,int i){
       if(i==nums.length){
        result.add(new ArrayList<>(curr));
        return;
       }
       curr.add(nums[i]);
       back(nums,result,curr,i+1);
       curr.remove(curr.size()-1);
       back(nums,result,curr,i+1);
    }
}
