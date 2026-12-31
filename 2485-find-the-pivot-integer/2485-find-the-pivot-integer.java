class Solution {
    public int pivotInteger(int n) {
        int sum=0;
        for(int i=1;i<=n;i++){
           sum += i;
        }
        int leftsum=0;
        for(int i=1;i<=n;i++){
            leftsum += i;
            
            if(leftsum == sum-leftsum + i){
                return i;
            }
        }
        return -1;
    }
}