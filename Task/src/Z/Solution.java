package Z;

public class Solution {
    public static int countTriplets(int k, int s) {
        int count = 0;

        for (int x = 0; x <= k; x++) {
            for (int y = 0; y <= k; y++) {
                int z = s - x - y;

                if (z >= 0 && z <= k) {
                    count++;
                }
            }
        }

        return count;
    }
}