class Pair {
    public int value;
    public int count;

    public Pair(int value, int count) {
        this.value = value;
        this.count = count;
    }
}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> counts = new HashMap<>();

        for (int num : nums) {
            if (!counts.containsKey(num)) {
                counts.put(num, 1);
            } else {
                var newInt = counts.get(num) + 1;
                counts.put(num, newInt);
            }
        }

        PriorityQueue<Pair> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.count, a.count)
        );

        counts.forEach((key, val) -> {
            heap.add(new Pair(key, val));
        });

        int[] valsToReturn = new int[k];
        for (int i = 0; i < k; i++) {
            valsToReturn[i] = heap.poll().value;
        }

        return valsToReturn;
    }
}
