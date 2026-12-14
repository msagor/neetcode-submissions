//this is basically - https://neetcode.io/problems/find-median-in-a-data-stream/question?list=neetcode150

class Solution {

    PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>(Collections.reverseOrder());

    PriorityQueue<Integer> minHeap =
        new PriorityQueue<>();

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // 1. Insert elements from the first array
        for (int num : nums1) {
            addNum(num);
        }

        // 2. Insert elements from the second array
        for (int num : nums2) {
            addNum(num);
        }

        // 3. Find median
        return findMedian();
    }

    public void addNum(int num) {

        // Insert into the appropriate heap
        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.offer(num);
        } else {
            minHeap.offer(num);
        }

        // Rebalance the heaps
        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.offer(maxHeap.poll());
        }

        if (minHeap.size() > maxHeap.size() + 1) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {

        // MaxHeap has more elements
        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
        }

        // MinHeap has more elements
        if (minHeap.size() > maxHeap.size()) {
            return minHeap.peek();
        }

        // Both heaps have equal number of elements
        return ((double) maxHeap.peek() + minHeap.peek()) / 2.0;
    }
}