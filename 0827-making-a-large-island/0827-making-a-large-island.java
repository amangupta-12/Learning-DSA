
class DSU {
    List<Integer> size = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();

    public DSU(int n) {
        for (int i = 0; i < n; i++) {
            size.add(1);
            parent.add(i);
        }
    }

    public int find(int node) {
        if (node == parent.get(node))
            return node;

        int val = find(parent.get(node));
        parent.set(node, val);
        return val;
    }

    public void unionBySize(int x, int y) {
        int ulpx = find(x);
        int ulpy = find(y);

        if (ulpx == ulpy)
            return;

        if (size.get(ulpx) < size.get(ulpy)) {
            parent.set(ulpx, ulpy);
            size.set(ulpy, size.get(ulpy) + size.get(ulpx));
        } else {
            parent.set(ulpy, ulpx);
            size.set(ulpx, size.get(ulpx) + size.get(ulpy));
        }
    }

    public int getSize(int node) {
        return size.get(find(node));
    }
}

class Solution {

    public int largestIsland(int[][] grid) {

        int n = grid.length;
        DSU ds = new DSU(n * n);

    
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0)
                    continue;

                int node = i * n + j;

                for (int k = 0; k < 4; k++) {
                    int x = i + dx[k];
                    int y = j + dy[k];

                    if (x < 0 || y < 0 || x >= n || y >= n)
                        continue;

                    if (grid[x][y] == 1) {
                        int adjNode = x * n + y;
                        ds.unionBySize(node, adjNode);
                    }
                }
            }
        }

        
        int max = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1)
                    continue;

                HashSet<Integer> set = new HashSet<>();

                for (int k = 0; k < 4; k++) {
                    int x = i + dx[k];
                    int y = j + dy[k];

                    if (x < 0 || y < 0 || x >= n || y >= n)
                        continue;

                    if (grid[x][y] == 1) {
                        int root = ds.find(x * n + y);
                        set.add(root);
                    }
                }

                int ans = 1;

                for (int root : set) {
                    ans += ds.size.get(root);
                }

                max = Math.max(max, ans);
            }
        }

        
        for (int i = 0; i < n * n; i++) {
            max = Math.max(max, ds.getSize(i));
        }

        return max;
    }
}
