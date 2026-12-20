class Solution {

    public long subArrayRanges(int[] arr) {

        long sumMin = 0;
        long sumMax = 0;

        int n = arr.length;

        int[] ns = new int[n]; // next smaller
        int[] ps = new int[n]; // previous smaller or equal
        int[] pg = new int[n]; // previous greater or equal
        int[] ng = new int[n]; // next greater

        // Find next strictly smaller element
        Stack<Integer> next = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {

            while (!next.empty() && arr[next.peek()] >= arr[i])
                next.pop();

            ns[i] = next.empty() ? n : next.peek();

            next.push(i);
        }

        // Find previous smaller or equal element
        Stack<Integer> prev = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!prev.empty() && arr[prev.peek()] > arr[i])
                prev.pop();

            ps[i] = prev.empty() ? -1 : prev.peek();

            prev.push(i);
        }

        next.clear();
        prev.clear();

        // Find next strictly greater element
        for (int i = n - 1; i >= 0; i--) {

            while (!next.empty() && arr[next.peek()] <= arr[i])
                next.pop();

            ng[i] = next.empty() ? n : next.peek();

            next.push(i);
        }

        // Find previous greater or equal element
        for (int i = 0; i < n; i++) {

            while (!prev.empty() && arr[prev.peek()] < arr[i])
                prev.pop();

            pg[i] = prev.empty() ? -1 : prev.peek();

            prev.push(i);
        }

        // Calculate contribution of every element
        // as a minimum and as a maximum
        for (int i = 0; i < n; i++) {

            sumMin += (long) arr[i] * (i - ps[i]) * (ns[i] - i);

            sumMax += (long) arr[i] * (i - pg[i]) * (ng[i] - i);
        }

        return sumMax - sumMin;
    }
}