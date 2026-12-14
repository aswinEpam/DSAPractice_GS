class Solution {
    public int missingNumber(int[] nums) {
        HashSet<Integer> unique = new HashSet<>();
        for(int n : nums) {
            unique.add(n);
        }

        for(int i = 0; i <= nums.length; i++) {
            if(!unique.contains(i)) return i;
        }
        return -1;
    }
}

class Solution {
    public int missingNumber(int[] nums) {
        int currentSum = 0;
        for(int n : nums) {
            currentSum += n;
        }
        int n = nums.length;
        return (n * (n + 1)/ 2) - currentSum;
    }
}