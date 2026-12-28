class Solution {
    public long minSum(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;

        long sum1 = 0 , sum2 = 0;
        int z1 = 0, z2 = 0;
         
        for(int x : nums1){
            sum1+=x;
            if(x == 0) z1++;
        }

        for(int x : nums2){
            sum2+=x;
            if(x == 0) z2++;
        }

        long min1 = sum1 + z1;
        long min2 = sum2 + z2;

        if(min1 > min2 && z2 == 0){
            return -1;
        }

        if(min2 > min1 && z1 == 0){
            return -1;
        }

        return Math.max(min1,min2);
    }
}