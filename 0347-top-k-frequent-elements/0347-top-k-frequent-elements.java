class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> h=new HashMap<>();
        int[] m=new int[k];
        int u=nums.length;
        for(int n:nums){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        PriorityQueue<Integer> pq= new PriorityQueue<>((a,b)->h.get(a)-h.get(b)) ;
        for(int key:h.keySet()){
            pq.add(key);
            if(pq.size()>k){
                pq.poll();
            }
        }
        for(int i=0;i<k;i++){
            m[i]=pq.poll();
        }
        return m;
    }
}