class KthLargest {
    
    List<Integer> arr;
    int K;

    public KthLargest(int k, int[] nums) {
        K = k;
        arr = new ArrayList();
        for (int i = 0; i < nums.length; i++) {
            arr.add(nums[i]);
        }
    }

    public int add(int val) {
        arr.add(val);
        Collections.sort(arr);
        return arr.get(arr.size() - K);
    }

    // time: O(m * nlogn)
    // space: O(m) 
    // Where m is the number of calls made to add() 
    // and n is the current size of the array
}
