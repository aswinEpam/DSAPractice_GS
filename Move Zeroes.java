class Solution {
    public void moveZeroes(int[] nums) {
        int z = 0;        
        while(z < nums.length && nums[z] != 0){
            z++;
        }
        if(z == nums.length) return;
        int nz = z + 1;
        while(nz < nums.length && nums[nz] == 0) {
            nz++;
        }
        if(nz == nums.length) return;

        while(z < nums.length && nz < nums.length) {
            if(nums[z] == 0 && nums[nz] != 0 && z < nz) {
                // System.out.println("SWAP");
                int temp = nums[z];
                nums[z] = nums[nz];
                nums[nz] = temp;
            }
            z++;
            nz++;
            while(z < nums.length && nums[z] != 0) {
                z++;
            }
            while(nz < nums.length && nums[nz] == 0) {
                nz++;
            }
        }

    }
}