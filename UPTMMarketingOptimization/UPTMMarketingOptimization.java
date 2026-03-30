import java.util.*;

public class UPTMMarketingOptimization {
    // Cost Matrix (Adjacency Matrix)
    static int[][] costMatrix = {
            {0, 15, 25, 35},
            {15, 0, 30, 28},
            {25, 30, 0, 20},
            {35, 28, 20, 0}
        };

    // Location names
    static String[] locations = {"UPTM", "City B", "City C", "City D"};

    // Greedy TSP
    public static String greedyMCOP(int[][] dist) {
        //Greedy Algorithm logic
        int n = dist.length;
        boolean[] visited = new boolean[n];
        int totalCost = 0;
        int curr = 0; 
        visited[curr] = true;
        StringBuilder path = new StringBuilder(locations[curr]);

        for (int i = 0; i < n - 1; i++) {
            int nextCity = -1, minDistance = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && dist[curr][j] < minDistance) {
                    minDistance = dist[curr][j];
                    nextCity = j;
                }
            }
            if (nextCity != -1) {
                visited[nextCity] = true;
                totalCost += minDistance;
                path.append(" -> ").append(locations[nextCity]);
                curr = nextCity;
            }
        }
        totalCost += dist[curr][0];
        path.append(" -> ").append(locations[0]);
        return "Greedy Route: " + path.toString() + " | Total Cost: " + totalCost; 
    }//end of a static method

    // Dynamic Programming TSP
    public static String dynamicProgrammingMCOP(int[][] dist) {
        //Dynamic Programming Algorithm logic
        int n = dist.length;
        int VISITED_ALL = (1 << n) - 1;
        int[][] memo = new int[n][1 << n];
        String[][] paths = new String[n][1 << n];
        for (int[] row : memo) Arrays.fill(row, -1);
        int minCost = dynamicProgrammingMCOPHelper(0, 1, dist, memo, VISITED_ALL, paths);
        return "Dynamic Programming Route: UPTM -> " + paths[0][1] + " | Total Cost: " + minCost;
    }//end of a static method

    private static int dynamicProgrammingMCOPHelper(int pos, int mask, int[][] dist, int[][] memo, int VISITED_ALL, String[][] paths) {
        //private recursive method for Dynamic
        // Programming algorithm logic
        if (mask == VISITED_ALL) { paths[pos][mask] = "UPTM"; return dist[pos][0]; }
        if (memo[pos][mask] != -1) return memo[pos][mask];
        int ans = Integer.MAX_VALUE;
        String bestPath = "";
        for (int city = 0; city < dist.length; city++) {
            if ((mask & (1 << city)) == 0) {
                int newCost = dist[pos][city] + dynamicProgrammingMCOPHelper(city, mask | (1 << city), dist, memo, VISITED_ALL, paths);
                if (newCost < ans) { ans = newCost; bestPath = locations[city] + " -> " + paths[city][mask | (1 << city)]; }
            }
        }
        paths[pos][mask] = bestPath;
        return memo[pos][mask] = ans;
    }//end of a static method

    // Backtracking TSP
    public static String backtrackingMCOP(int[][] dist) {
        //Backtracking Algorithm logic
        int n = dist.length;
        boolean[] visited = new boolean[n];
        visited[0] = true;
        int[] minCost = {Integer.MAX_VALUE};
        StringBuilder bestPath = new StringBuilder(), currentPath = new StringBuilder(locations[0]);
        mcopBacktracking(0, dist, visited, n, 1, 0, minCost, currentPath, bestPath);
        return "Backtracking Route: " + bestPath.toString() + " | Total Cost: " + minCost[0];
    }//end of a static method 

    private static void mcopBacktracking(int pos, int[][] dist, boolean[] visited, int n, int count, int cost, int[] minCost, StringBuilder currentPath, StringBuilder bestPath) {
        //private recursive method for Backtracking
        // Algorithm logic
        if (count == n && dist[pos][0] > 0) {
            int finalCost = cost + dist[pos][0];
            if (finalCost < minCost[0]) { 
                minCost[0] = finalCost; 
                bestPath.setLength(0); 
                bestPath.append(currentPath).append(" -> ").append(locations[0]); 
            }
            return;
        }
        for (int i = 0; i < n; i++) {
            if (!visited[i] && dist[pos][i] > 0) {
                visited[i] = true;
                int lenBefore = currentPath.length();
                currentPath.append(" -> ").append(locations[i]);
                mcopBacktracking(i, dist, visited, n, count + 1, cost + dist[pos][i], minCost, currentPath, bestPath);
                visited[i] = false;
                currentPath.setLength(lenBefore);
            }
        }
    }//end of a static method

    /// Divide and Conquer TSP
    public static String divideAndConquerMCOP(int[][] dist) {
        //ivide and Conquer Algorithm logic
        // Write your code here
        boolean[] visited = new boolean[dist.length];
        visited[0] = true;
        int totalCost = divideAndConquerHelper(0, visited, dist, dist.length, 1);
        return "Divide & Conquer Route Total Cost: " + totalCost;
    }// end of a static method

    private static int divideAndConquerHelper(int curr, boolean[] visited, int[][] dist, int n, int count) {
        //private recursive method for Divide
        // and Conquer Algorithm logic

        if (allVisited(visited)) return dist[curr][0]; 

        int minCost = Integer.MAX_VALUE;
        for (int next = 0; next < n; next++) {
            if (!visited[next]) {
                visited[next] = true;
                int res = divideAndConquerHelper(next, visited, dist, n, count + 1);
                if (res != Integer.MAX_VALUE) minCost = Math.min(minCost, dist[curr][next] + res);
                visited[next] = false; 
            }
        }
        return minCost;
    }//end of a static method

    // to test whether all cities have been visited
    private static boolean allVisited(boolean[] visited) {
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }//end of a static method

    // Insertion Sort
    public static String insertionSort(int[] arr) {
        //Insertion Sort Algorithm logic
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i], j = i - 1;
            while (j >= 0 && arr[j] > key) { arr[j + 1] = arr[j]; j--; }
            arr[j + 1] = key;
        }
        return Arrays.toString(arr);
    }//end of a static method 

    // Binary Search
    public static String binarySearch(int[] arr, int target) {
        //Binary Search Algorithm logic
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) return String.valueOf(mid);
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return "-1";
    }//end of a static method

    // Min-Heap
    static class MinHeap {
        //Heap Algorithm logic
        private PriorityQueue<Integer> heap = new PriorityQueue<>();
        public void insert(int val) { heap.add(val); }

        public int extractMin() { return heap.isEmpty() ? -1 : heap.poll(); }
    }//end of a static method

    // Splay Tree
    static class SplayTree {
        //Splay Tree Algorithm logic
        static class Node { int key; Node left, right; Node(int k) { key = k; } }
        private Node root;
        private Node rightRotate(Node x) { Node y = x.left; x.left = y.right; y.right = x; return y; }

        private Node leftRotate(Node x) { Node y = x.right; x.right = y.left; y.left = x; return y; }

        private Node splay(Node root, int key) {
            if (root == null || root.key == key) return root;
            if (root.key > key) {
                if (root.left == null) return root;
                if (root.left.key > key) { root.left.left = splay(root.left.left, key); root = rightRotate(root); }
                else if (root.left.key < key) { root.left.right = splay(root.left.right, key); if (root.left.right != null) root.left = leftRotate(root.left); }
                return (root.left == null) ? root : rightRotate(root);
            } else {
                if (root.right == null) return root;
                if (root.right.key > key) { root.right.left = splay(root.right.left, key); if (root.right.left != null) root.right = rightRotate(root.right); }
                else if (root.right.key < key) { root.right.right = splay(root.right.right, key); root = leftRotate(root); }
                return (root.right == null) ? root : leftRotate(root);
            }
        }

        public void insert(int key) {
            if (root == null) { root = new Node(key); return; }
            root = splay(root, key);
            if (root.key == key) return;
            Node n = new Node(key);
            if (root.key > key) { n.right = root; n.left = root.left; root.left = null; }
            else { n.left = root; n.right = root.right; root.right = null; }
            root = n;
        }

        public boolean search(int key) { root = splay(root, key); return root != null && root.key == key; }
    }//end of a static method

    // Driver method
    public static void main(String[] args) {
        System.out.println("--- MCOP ALGORITHM COMPARISON ---");
        System.out.println(greedyMCOP(costMatrix));
        System.out.println(dynamicProgrammingMCOP(costMatrix));
        System.out.println(backtrackingMCOP(costMatrix));
        System.out.println(divideAndConquerMCOP(costMatrix));

        // Sorting and Searching
        System.out.println("\n--- SORTING AND SEARCHING ---");
        int[] testArr = {8, 3, 5, 1, 9, 2};
        System.out.println("Sorted Array: " + insertionSort(testArr));
        System.out.println("Binary Search (5 found at index): " + binarySearch(testArr, 5));

        // Min-Heap Test
        System.out.println("\n--- INDIVIDUAL DATA STRUCTURES ---");
        MinHeap heap = new MinHeap();
        heap.insert(10); heap.insert(3); heap.insert(15);
        System.out.println("Min-Heap Extract Min: " + heap.extractMin());

        // Splay Tree Test
        SplayTree tree = new SplayTree();
        tree.insert(20); tree.insert(10); tree.insert(30);
        System.out.println("Splay Tree Search (10 found): " + tree.search(10));
    }
}