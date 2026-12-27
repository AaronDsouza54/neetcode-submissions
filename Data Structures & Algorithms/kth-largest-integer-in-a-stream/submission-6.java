class KthLargest {
    private PriorityQueue<Integer> heap;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.heap = new PriorityQueue<>(k);
        
        for (int num : nums) {
            if (this.heap.size() < k) {
                this.heap.offer(num);
            } else if (num > this.heap.peek()) {
                heap.poll();
                heap.offer(num);
            }
        }
    }

    public int add(int val) {
        if (this.heap.size() < k) {
            this.heap.offer(val);
        } else if (val > this.heap.peek()) {
            heap.poll();
            heap.offer(val);
        }

        return this.heap.peek();
    }
}
