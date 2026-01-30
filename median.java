class median {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        if(m > n){
            return findMedianSortedArrays(nums2, nums1);
        }
        int left = (m+n+1)/2, lo = 0, hi = m;

        while(lo <= hi){
            int cut1 = (lo+hi)/2;
            int cut2 = left - cut1;

            int l1 = cut1 == 0 ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int l2 = cut2 == 0 ? Integer.MIN_VALUE : nums2[cut2 - 1];
            int r1 = cut1 == m ? Integer.MAX_VALUE : nums1[cut1];
            int r2 = cut2 == n ? Integer.MAX_VALUE : nums2[cut2];

            if(l1 <= r2 && l2 <= r1){
                if((m+n)%2 == 1){
                    return Math.max(l1,l2);
                }
                return (Math.max(l1,l2) + Math.min(r1,r2)) / 2.0;
            }
            else if(l1 > r2){  // ✅ FIXED: was l1>l2
                hi = cut1 - 1;
            }
            else{
                lo = cut1 + 1;     // ✅ FIXED: was lo = cut2 + 1
            }
        }
        return 0.0;
    }

    public static void main(String[] args) {
        median sol = new median();
        
        // Test Case 1: Example 1
        int[] nums1_1 = {1,3};
        int[] nums2_1 = {2};
        System.out.printf("Input: nums1=[1,3], nums2=[2]\nOutput: %.5f\n", 
                         sol.findMedianSortedArrays(nums1_1, nums2_1));
        // Expected: 2.00000
        
        // Test Case 2: Even length
        int[] nums1_2 = {1,2};
        int[] nums2_2 = {3,4};
        System.out.printf("Input: nums1=[1,2], nums2=[3,4]\nOutput: %.5f\n", 
                         sol.findMedianSortedArrays(nums1_2, nums2_2));
        // Expected: 2.50000
        
        // Test Case 3: One empty array
        int[] nums1_3 = {};
        int[] nums2_3 = {1};
        System.out.printf("Input: nums1=[], nums2=[1]\nOutput: %.5f\n", 
                         sol.findMedianSortedArrays(nums1_3, nums2_3));
        // Expected: 1.00000
        
        // Test Case 4: Larger arrays
        int[] nums1_4 = {2,4,6};
        int[] nums2_4 = {1,3,5,7};
        System.out.printf("Input: nums1=[2,4,6], nums2=[1,3,5,7]\nOutput: %.5f\n", 
                         sol.findMedianSortedArrays(nums1_4, nums2_4));
        // Expected: 4.00000 (merged: [1,2,3,4,5,6,7])
    }
}
