class Solution {
     private Set<List<Integer>> res;
    public List<List<Integer>> permuteUnique(int[] nums) {
        res = new HashSet<>();
         List<Integer> curr = new ArrayList<>();
         boolean[] visited = new boolean[nums.length];
         backtrack(nums,curr,visited);
         return new ArrayList<>(res);
    }
    public void backtrack(int[] nums,List<Integer> curr,boolean[] visited){
        if(curr.size()==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i = 0;i<nums.length;i++){
              if(visited[i])continue;
               curr.add(nums[i]);
               visited[i] = true;
                backtrack(nums,curr,visited);
                curr.remove(curr.size()-1);
                visited[i] = false;
        }
      
      
      
    }
}