class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int water =0;
        if(n<3) return 0;
        int lmax[]=new int[n];
        int rmax[]= new int[n];
        // building left max array
        lmax[0]=height[0];
        for(int i=1;i<n;i++)
           lmax[i]=Math.max(lmax[i-1],height[i]);
        // building right max array
        rmax[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--)
           rmax[i]=Math.max(rmax[i+1],height[i]);
        // calculating water
        for(int i=1;i<n-1;i++){
        water+=Math.min(lmax[i],rmax[i])-height[i];
        }
    return water;
    }
}