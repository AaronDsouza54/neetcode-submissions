class KthLargest {
    private PriorityQueue<Integer> heap;
    private int k;


    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.heap = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {
            this.heap.add(num);
        }
    }
    
    public int add(int val) {
        this.heap.add(val);

        var toAddBack = new int[this.k];
        Integer kthLargestElem = null;

        for (int i = 0; i < this.k; i++) {
            var temp = this.heap.poll();
            toAddBack[i] = temp;
            kthLargestElem = temp;
        }

        for (int num : toAddBack) {
            this.heap.add(num);
        }


        return kthLargestElem;
    }
}
