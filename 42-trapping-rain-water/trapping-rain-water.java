class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int water =0;
        int lMax=0 ,rMax=0;
        int l=0,r=n-1;
        if(n<3) return 0;
while(l<r){
    if(height[l]<=height[r]){
        if(lMax<=height[l]){
            lMax=height[l];
        }
        else{
            water+=lMax-height[l];
        }
        l++;
    }
    else{
        if(rMax<=height[r]){
            rMax=height[r];
        }
        else{
            water+=rMax-height[r];
        }
        r--;
    }
}
    return water;

    }
}