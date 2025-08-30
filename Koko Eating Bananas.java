class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long low=1;
        int n=piles.length;
        long high= Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(piles[i]>high){
                high=piles[i];
            }
        }
        while(low<=high){
            long mid=(low+high)/2;
            long total=0;
            for(int i=0;i<n;i++){
                if(piles[i]%mid!=0){
                    total+=(piles[i]/mid)+1;
                }
                else{
                    total+=(piles[i]/mid);
                }
            }
                if(total<=h){
                   high=mid-1;
                }
                else{
                   low=mid+1;
                }
            
        }
        return (int)low;
        
    }
}
