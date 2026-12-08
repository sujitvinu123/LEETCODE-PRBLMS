// class Solution {
//     public int minimumAverageDifference(int[] nums) {
//         int min=Integer.MAX_VALUE;
//         int[] p=new int[nums.length];
//         p[0]=nums[0];
//        for(int i=1;i<nums.length;i++){
//            p[i]=p[i-1]+nums[i];
//        }
//        int ans=0;
//        for(int i=0;i<nums.length;i++){
//             int n=p[i]/(i+1);
//             int d=0;
//          if (i != nums.length-1) {
//                 d = (p[nums.length-1] - p[i]) / (nums.length-i-1);
//             }
//             if (Math.abs(n-d) < min) {
//     min = Math.abs(n-d);
//     ans = i;
// }

//        }
//        return ans;
    
// }}


class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min = Long.MAX_VALUE;
        long[] p = new long[nums.length];

        p[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            p[i] = p[i-1] + nums[i];
        }

        int ans = 0;

        for (int i = 0; i < nums.length; i++) {
            long n = p[i] / (i+1);
            long d = 0;

            if (i != nums.length-1) {
                d = (p[nums.length-1] - p[i]) / (nums.length-i-1);
            }

            long diff = Math.abs(n-d);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
