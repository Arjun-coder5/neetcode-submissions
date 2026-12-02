class Solution {
    public List<List<Integer>> combinationSum2(int[] c, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(c);
        List<Integer> curr = new ArrayList<>();
        backtrack(c,target,result,0,curr,0);
        return result;
    }
    public void backtrack(int[] c,int target,List<List<Integer>> result,int i,List<Integer> curr,int total){
        if(total==target){
           result.add(new ArrayList<>(curr));
            return;
        }
        if(total>target||i==c.length){
            return;
        }
      curr.add(c[i]);
      backtrack(c,target,result,i+1,curr,total+c[i]);
      curr.remove(curr.size()-1);
      while(i+1<c.length&&c[i]==c[i+1]){
       i++;
      }
      backtrack(c,target,result,i+1,curr,total);
    }
}
