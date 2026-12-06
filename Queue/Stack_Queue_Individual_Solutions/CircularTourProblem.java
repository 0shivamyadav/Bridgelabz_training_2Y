public class CircularTourProblem {

    // Returns a valid starting pump index, or -1 if no tour is possible.
    public static int circularTour(int[] petrol, int[] distance) {
        if (petrol == null || distance == null || petrol.length != distance.length) {
            throw new IllegalArgumentException("Arrays must have the same length");
        }

        int n = petrol.length;
        if (n == 0) {
            return -1;
        }

        int start = 0;
        int currentBalance = 0;
        int totalBalance = 0;

        for (int i = 0; i < n; i++) {
            int difference = petrol[i] - distance[i];

            currentBalance += difference;
            totalBalance += difference;

            if (currentBalance < 0) {
                start = i + 1;
                currentBalance = 0;
            }
        }

        return totalBalance >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};

        System.out.println("Starting pump index: "
                + circularTour(petrol, distance));
    }
}

/*
Logic:
- At each pump, calculate petrol[i] - distance[i].
- Keep a running balance and total balance.
- If running balance becomes negative, the current start cannot work.
  Try the next pump as the starting point.
- If total balance is negative, no complete tour is possible.

Time complexity: O(n)
Auxiliary space: O(1)
*/
