 /*
  * LeetCode 1992. Find All Groups of Farmland
  */

import java.util.*;
class Solution {
    public int[][] findFarmland(int[][] land) {

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[0].length; j++) {

                if (land[i][j] == 1) {
                    int r = i;
                    int c = j;

                    // Find bottom row
                    while (r + 1 < land.length &&
                           land[r + 1][j] == 1) {
                        r++;
                    }

                    // Find right column
                    while (c + 1 < land[0].length &&
                           land[i][c + 1] == 1) {
                        c++;
                    }

                    // Store farmland coordinates
                    ans.add(new int[]{i, j, r, c});

                    // Mark visited farmland as 0
                    for (int x = i; x <= r; x++) {
                        for (int y = j; y <= c; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
