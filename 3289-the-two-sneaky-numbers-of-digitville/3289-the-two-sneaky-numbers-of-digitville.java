class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int arr[] = new int[2];
        HashMap <Integer,Integer> map = new HashMap<>();
        int index = 0;

        for(int i=0;i<nums.length;i++){
            int count = map.getOrDefault(nums[i],0)+1;
            map.put(nums[i],count);
            if(count == 2){
                arr[index++] = nums[i];
                if(index == 2){
                    return arr;
                }
            }
        }
        return arr;
    }
}