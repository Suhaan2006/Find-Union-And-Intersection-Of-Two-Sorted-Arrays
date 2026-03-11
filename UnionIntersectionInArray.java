class UnionIntersection {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 4, 5, 7};
        int[] arr2 = {2, 3, 5, 6};

        System.out.println("Union:");
        printUnion(arr1, arr2);

        System.out.println("\nIntersection:");
        printIntersection(arr1, arr2);
    }

    // --- UNION LOGIC ---
    static void printUnion(int[] arr1, int[] arr2) {
        int i = 0; // Pointer for arr1
        int j = 0; // Pointer for arr2

        // Walk through both arrays until one ends
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                // Number in arr1 is smaller, print it and move its pointer
                System.out.print(arr1[i++] + " ");
            } else if (arr2[j] < arr1[i]) {
                // Number in arr2 is smaller, print it and move its pointer
                System.out.print(arr2[j++] + " ");
            } else {
                // They are the same! Print once and move both to skip duplicates
                System.out.print(arr1[i++] + " ");
                j++;
            }
        }

        // If arr1 still has numbers left, print them
        while (i < arr1.length) System.out.print(arr1[i++] + " ");
        // If arr2 still has numbers left, print them
        while (j < arr2.length) System.out.print(arr2[j++] + " ");
    }

    // --- INTERSECTION LOGIC ---
    static void printIntersection(int[] arr1, int[] arr2) {
        int i = 0; // Pointer for arr1
        int j = 0; // Pointer for arr2

        // Walk until either array ends (intersection needs BOTH to have values)
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                // arr1 is lagging behind, move it forward to find a match
                i++;
            } else if (arr2[j] < arr1[i]) {
                // arr2 is lagging behind, move it forward to find a match
                j++;
            } else {
                // MATCH FOUND! Print it and move both forward
                System.out.print(arr1[i] + " ");
                i++;
                j++;
            }
        }
    }
}