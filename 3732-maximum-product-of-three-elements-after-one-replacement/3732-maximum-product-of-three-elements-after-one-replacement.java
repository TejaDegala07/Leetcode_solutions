class Solution {
    public long maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE,max2=Integer.MIN_VALUE;
        int min1=Integer.MAX_VALUE,min2=Integer.MAX_VALUE;

        for(int i=0;i<nums.length;i++){
            if(nums[i]>max1){
                max2=max1;
                max1=nums[i];
            }
            else if(nums[i]>max2) max2=nums[i];


            if(nums[i]<min1){
                min2=min1;
                min1=nums[i];
            }
            else if(nums[i]<min2) min2=nums[i];
        }

        // return Math.max((long) max1 * max2, (long) min1 * min2);
        // if(max1>0 && max2>0) return max1*max2*Math.pow(10,5);
        // else if(max1>0) return max1*min1*Math.pow(10,-5);
        // else if(max2>0) return max2*min1*Math.pow(10,-5);

        // return min1*min2*Math.pow(10,-5);
        long a = (long) max1 * max2 * 100000;
        long b = (long) min1 * min2 * 100000;
        long c=(long)max1*min1 * -100000;
        
        return Math.max(a, Math.max(b,c));
    }
}