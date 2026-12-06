class Solution {
    public List<String> letterCombinations(String digits) {
      
        List<String> res = new ArrayList<>();
          if (digits.length() == 0) {
    return res;
}
        StringBuilder  curr = new StringBuilder();
        HashMap<Integer,String> map = new HashMap<>();
        map.put(2, "abc");
        map.put(3, "def");
        map.put(4, "ghi");
        map.put(5, "jkl");
        map.put(6, "mno");
        map.put(7, "pqrs");
        map.put(8, "tuv");
        map.put(9, "wxyz");
        backtrack(digits, 0, curr, res, map);
        
        return res;
    }
   public void backtrack(String digits, int idx, StringBuilder curr,
                      List<String> res, HashMap<Integer, String> map) {

    if (idx == digits.length()) {
        res.add(curr.toString());
        return;
    }
    

    int digit = digits.charAt(idx) - '0';
    String letters = map.get(digit);

    for (int i = 0; i < letters.length(); i++) {

        curr.append(letters.charAt(i));

        backtrack(digits, idx + 1, curr, res, map);

        curr.deleteCharAt(curr.length() - 1);
    }
}
}
