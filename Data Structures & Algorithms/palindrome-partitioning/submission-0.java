class Solution {
    List<List<String>> res;
    public List<List<String>> partition(String s) {
        res = new ArrayList<>();
        List<String> curr = new ArrayList<>();
        backtrack(s,res,curr,0);
        return res;
    }
    public void backtrack(String s,List<List<String>> res,List<String> curr,int i){
        char[] arr = s.toCharArray();
        if (i == s.length()) {
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int j = i;j<s.length();j++){
            String sub = s.substring(i,j+1);
            if(isPal(sub)){
                curr.add(sub);
                backtrack(s,res,curr,j+1);
                curr.remove(curr.size()-1);
            }
        }
    }
    public boolean isPal(String sub){
      int left = 0;
      int right = sub.length()-1;
      while(left<right){
        if(sub.charAt(left)!=sub.charAt(right)){
               return false;
        }
        left++;
        right--;
      }
      return true;
    }
}
