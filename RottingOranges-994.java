class Pair {
    int first;
    int second;

    Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        int fresh = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1) fresh++;
                else if(grid[i][j] == 2) q.add(new Pair(i, j));
            }
        }
        int time = 0;
        while(!q.isEmpty() && fresh > 0) {
            int size = q.size();
            time++;
            while(size-- > 0) {
                Pair curr = q.poll();
                int row = curr.first;
                int column = curr.second;

                // first we go in upward direction {-1, 0}
                if(row - 1 >= 0) {
                    if(grid[row - 1][column] == 1) {
                        grid[row - 1][column] = 2;
                        q.add(new Pair(row - 1, column));
                        fresh--;
                    }
                }

                //left {0, -1}
                if(column - 1 >= 0) {
                    if(grid[row][column - 1] == 1) {
                        grid[row][column - 1] = 2;
                        q.add(new Pair(row, column - 1));
                        fresh--;
                    }
                }

                //right {0, 1}
                if(column + 1 < m) {
                    if(grid[row][column + 1] == 1) {
                        grid[row][column + 1] = 2;
                        q.add(new Pair(row, column + 1));
                        fresh--;
                    }
                }


                //downward {1, 0}

                if(row + 1 < n) {
                    if(grid[row + 1][column] == 1) {
                        grid[row + 1][column] = 2;
                        q.add(new Pair(row + 1, column));
                        fresh--;
                    }
                }
            }
        }

        if(fresh != 0) {
            return -1;
        }

        return time;

    }
}