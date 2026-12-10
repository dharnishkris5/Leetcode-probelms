class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int []arr=new int [1000001];

        for(int i=0;i<nums.length;i++){
            arr[nums[i]]=i;

        }
        for(int[] p :operations){
            int ind=p[0];
            int inde=p[1];

            int index=arr[ind];
            nums[index]=inde;
            arr[inde]=index;

        }
        return nums;

    }
}