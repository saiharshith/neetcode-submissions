class CountSquares {
    private Map<List<Integer>,Integer> freqMap;
    public CountSquares() {
        freqMap = new HashMap<>();
    }
    
    public void add(int[] point) {
        List<Integer> p = Arrays.asList(point[0],point[1]);
        freqMap.put(p,freqMap.getOrDefault(p,0)+1);
    }
    
    public int count(int[] point) {
        int px=point[0],py=point[1];
        int ans=0;
        for(List<Integer> diag : freqMap.keySet()){
            int x=diag.get(0), y=diag.get(1);
            if(Math.abs(x-px)==Math.abs(y-py) && px!=x){
                ans+=freqMap.get(diag)*freqMap.getOrDefault(Arrays.asList(x,py),0)*freqMap.getOrDefault(Arrays.asList(px,y),0);    
            }
        }

        return ans;
    }
}
