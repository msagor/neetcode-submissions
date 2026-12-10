
//done on leetcode
//see the picture - https://drive.google.com/file/d/1PqSEttaIzhmztwAsANHAwFCRXQ6lfv1c/view?usp=sharing
class MedianFinder {

    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;

    public MedianFinder() {

        // Stores the larger half
        minHeap = new PriorityQueue<>();

        // Stores the smaller half
        maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b, a)
        );
    }

    public void addNum(int num) {

        // Step 1: Decide which heap receives the number
        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.offer(num);
        } else {
            minHeap.offer(num);
        }

        // Step 2: Balance the heaps
        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.offer(maxHeap.poll());
        }

        if (minHeap.size() > maxHeap.size() + 1) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {

        // Odd number of elements
        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
        }

        if (minHeap.size() > maxHeap.size()) {
            return minHeap.peek();
        }

        // Even number of elements
        return ((double) maxHeap.peek() + minHeap.peek()) / 2.0;
    }
}
