class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int c=operations[i][0];
            int n=operations[i][1];
            int index=map.get(c);
            if(map.containsKey(c)){
                nums[index]=n;
                map.remove(c);
                map.put(n,index);
            }
            
        }
        return nums;
    }
}