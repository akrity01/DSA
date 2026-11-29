
class Solution {

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {

        // Initialize DSU
        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        // Process requests in the given order
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            // Find the groups of u and v
            int rootU = find(parent, u);
            int rootV = find(parent, v);

            // Already in the same group
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canMerge = true;

            // Check every restriction
            for (int[] restriction : restrictions) {

                int x = restriction[0];
                int y = restriction[1];

                int rootX = find(parent, x);
                int rootY = find(parent, y);

                // Would merging these groups violate a restriction?
                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {

                    canMerge = false;
                    break;
                }
            }

            // Merge only if no restriction is violated
            if (canMerge) {
                union(parent, size, rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    // Find the representative of a group
    private int find(int[] parent, int x) {

        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }

    // Merge two groups using union by size
    private void union(int[] parent, int[] size, int a, int b) {

        int rootA = find(parent, a);
        int rootB = find(parent, b);

        if (rootA == rootB) {
            return;
        }

        // Attach the smaller group under the larger group
        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }
}
