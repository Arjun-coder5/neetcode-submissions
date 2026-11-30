class MedianFinder {
        ArrayList<Integer> al;
    public MedianFinder() {
        al = new ArrayList<>();
    }
    
    public void addNum(int num){
        al.add(num);
    }
    
    public double findMedian() {
        Collections.sort(al);
      int n =   al.size();
      if(n%2==1){
        return al.get(n/2);
      }
        return (al.get(n / 2 - 1) + al.get(n / 2))/2.0;
    }
}
