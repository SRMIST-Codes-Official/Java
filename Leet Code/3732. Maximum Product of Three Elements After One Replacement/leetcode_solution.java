class Solution {
    public long maxProduct(int[] nums) {
        long m1=Long.MIN_VALUE;
        long m2=Long.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            long v=Math.abs(nums[i]);
            if(v>=m1){
                m2=m1;
                m1=v;
            }else if(v>m2){
                m2=v;
            }
        }
        return m1*m2*100000;
    }
}