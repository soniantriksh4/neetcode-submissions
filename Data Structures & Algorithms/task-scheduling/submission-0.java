

class Solution {
    public int leastInterval(char[] tasks, int n) {

        // Step 1: Count task frequencies
        int[] freq = new int[26];

        for (char task : tasks) {
            freq[task - 'A']++;
        }

        // Step 2: Create Max Heap
        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        for (int f : freq) {
            if (f > 0) {
                maxHeap.add(f);
            }
        }

        // Step 3: Cooldown Queue
        Queue<int[]> cooldown = new LinkedList<>();

        int time = 0;

        // Step 4: Execute tasks
        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {

            time++;

            // Check whether a task's cooldown is finished
            if (!cooldown.isEmpty() &&
                cooldown.peek()[1] <= time) {

                maxHeap.add(cooldown.poll()[0]);
            }

            // Execute highest-frequency task
            if (!maxHeap.isEmpty()) {

                int remaining = maxHeap.poll() - 1;

                // If task still remains, put it in cooldown
                if (remaining > 0) {
                    cooldown.add(
                        new int[]{remaining, time + n + 1}
                    );
                }
            }
        }

        return time;
    }
}
