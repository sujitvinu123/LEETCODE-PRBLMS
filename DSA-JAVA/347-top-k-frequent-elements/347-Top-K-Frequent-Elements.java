class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] arr=new int[k];
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)-> map.get(a)-map.get(b));
        for(int i:map.keySet()){
            pq.add(i);
            if(pq.size()>k)pq.poll();
        }
        int[] a=new int[k];
        for(int i=0;i<k;i++){
         a[i]=pq.poll();
        }
        return a;
    }
}