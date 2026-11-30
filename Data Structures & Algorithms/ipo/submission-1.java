class Solution {
    public int findMaximizedCapital(int k, int w, int[] profit, int[] capital) {
        // bf : 
        boolean[] visit = new boolean[profit.length];
        for(int i = 0;i<k;i++){
               int maxProfit = -1;
                int maxIdx = -1;
            for(int j = 0;j<profit.length;j++){
                if(capital[j]<=w&&!visit[j]){
                    if(profit[j]>maxProfit){
                        maxProfit = profit[j];
                        maxIdx = j;
                    }
                }
            }
            if(maxIdx ==-1){
                        break;
                    }
                    w += maxProfit;
                    visit[maxIdx]  = true;
        }
        return w;
    }
}