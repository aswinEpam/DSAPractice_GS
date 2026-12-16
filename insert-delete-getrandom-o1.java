class RandomizedSet {
    private HashMap<Integer, Integer> numIxMap;
    private List<Integer> dataStore;
    int n;
    Random random;
    public RandomizedSet() {
        numIxMap = new HashMap<>();
        dataStore = new ArrayList<>();
        n = 0;
        random = new Random();
    }
    
    public boolean insert(int val) {
        // System.out.println("Insert " + val);
        if(numIxMap.containsKey(val)) {
            return false;
        }
        if(dataStore.size() > n) {
            dataStore.set(n, val);
        } else {
            dataStore.add(val);
        }
        numIxMap.put(val, n);
        n++;
        // System.out.println("n: " + n);
        return true;
    }
    
    public boolean remove(int val) {
        // System.out.println("Remove " + val);
        if(!numIxMap.containsKey(val)) {
            return false;
        }
        int ix = numIxMap.get(val);
        // System.out.println("Ix " + ix);
        int replacementVal = dataStore.get(n - 1);
        // System.out.println("replacementVal " + replacementVal);
        numIxMap.remove(val);
        if(ix != n - 1) {
            dataStore.set(ix, replacementVal);
            numIxMap.remove(replacementVal);
            numIxMap.put(replacementVal, ix);
        }
        n--;
        // System.out.println("n: " + n);
        return true;
    }
    
    public int getRandom() {
        int ix = random.nextInt(0, n);
        return dataStore.get(ix);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */