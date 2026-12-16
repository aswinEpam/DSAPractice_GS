class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> res = new ArrayList<>();
        
        int[] lastOccurrence = new int[26];
        for(int i = 0; i < s.length(); i++) {
            lastOccurrence[s.charAt(i) - 'a'] = i;
        }

        int partitionEnd = 0, partitionStart = 0;
        for(int i = 0; i < s.length(); i++) {
            partitionEnd = Math.max(partitionEnd, lastOccurrence[s.charAt(i) - 'a']);
            if(partitionEnd == i) {
                res.add(i - partitionStart + 1);
                partitionStart = i + 1;
            }
        }
        return res;



    }
}