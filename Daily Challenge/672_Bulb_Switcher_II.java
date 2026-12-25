import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        Set<String> states = new HashSet<>();
        states.add("1".repeat(n));

        for (int p = 0; p < presses; p++) {
            Set<String> next = new HashSet<>();

            for (String state : states) {
                for (int button = 0; button < 4; button++) {
                    char[] bulbs = state.toCharArray();

                    for (int i = 0; i < n; i++) {
                        boolean flip = false;

                        if (button == 0) {
                            flip = true;
                        } else if (button == 1 && (i + 1) % 2 == 0) {
                            flip = true;
                        } else if (button == 2 && (i + 1) % 2 == 1) {
                            flip = true;
                        } else if (button == 3 && i % 3 == 0) {
                            flip = true;
                        }

                        if (flip) {
                            bulbs[i] = bulbs[i] == '1' ? '0' : '1';
                        }
                    }

                    next.add(new String(bulbs));
                }
            }

            states = next;
        }

        return states.size();
    }
}