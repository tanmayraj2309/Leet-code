class Solution {
    public int trap(int[] height) {
        // need smaller to store cap of each building between min(lmax,rmax)-arr[i]
        int total = 0;
    //  int n=nums.length;
     int l=0;
     int r=height.length -1;
     int lmax=0;
     int rmax=0;
     while(l<r){
        if(height[l]<= height[r]){
            if(lmax>height[l]){
            total+=lmax-height[l];}
            else{
                lmax=height[l];

            }
            l=l+1;
        }
        else{
            if(rmax>height[r]){
                total+=rmax-height[r];
            }  else{
                rmax=height[r];

            }
            r=r-1;
        }

     }
     return total;
       
    }
}
