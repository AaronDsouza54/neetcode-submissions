class KthLargest {
    private PriorityQueue<Integer> heap;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.heap = new PriorityQueue<>();
        
        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {
        this.heap.add(val);

        if (this.heap.size() > this.k) {
            this.heap.poll();
        }

        return this.heap.peek();
    }
}
