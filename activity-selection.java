class Solution {
    public int activitySelection(int[] start, int[] finish) {
        // code here
        int n = start.length;
        int[][] activities = new int[n][2];
        PriorityQueue<Integer> endTimeQueue = new PriorityQueue<>((a, b) 
        -> Integer.compare(a, b));
        for(int i = 0; i < n; i++) {
            activities[i][0] = start[i];
            activities[i][1] = finish[i];
        }
        Arrays.sort(activities, (a, b) -> Integer.compare(a[1], b[1]));
        int count = 1;
        int task = 0;
        
        for(int i = 1; i < n; i++) {
            if(activities[i][0] > activities[task][1]) {
                count++;
                task = i;
            }
        }
        return count;
    }
}
