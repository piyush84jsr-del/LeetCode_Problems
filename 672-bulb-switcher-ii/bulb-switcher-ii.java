
import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 0; i < Math.min(n, 6); i++) {
                int bulb = 1; // Initially ON

                // Button 1: Flip all bulbs
                if ((mask & 1) != 0) {
                    bulb ^= 1;
                }

                // Button 2: Flip even positions
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) {
                    bulb ^= 1;
                }

                // Button 3: Flip odd positions
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) {
                    bulb ^= 1;
                }

                // Button 4: Flip positions 1, 4, 7...
                if ((mask & 8) != 0 && i % 3 == 0) {
                    bulb ^= 1;
                }

                if (bulb == 1) {
                    state |= (1 << i);
                }
            }

            states.add(state);
        }

        return states.size();
    }
}
