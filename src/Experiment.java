public class Experiment {
    private final Sorter sorter;
    private final Searcher searcher;

    public Experiment(Sorter sorter, Searcher searcher) {
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public long measureSortTime(int[] arr, String type) {
        int repetitions = getSortRepetitions(arr.length);
        long totalTime = 0;

        for (int i = 0; i < repetitions; i++) {
            int[] copy = arr.clone();

            long startTime = System.nanoTime();

            if ("basic".equalsIgnoreCase(type)) {
                sorter.basicSort(copy);
            } else if ("advanced".equalsIgnoreCase(type)) {
                sorter.advancedSort(copy);
            } else {
                throw new IllegalArgumentException("Unknown sort type: " + type);
            }

            long endTime = System.nanoTime();
            totalTime += (endTime - startTime);
        }

        return totalTime / repetitions;
    }

    public long measureSearchTime(int[] arr, int target) {
        int repetitions = getSearchRepetitions(arr.length);

        long startTime = System.nanoTime();
        int indexSum = 0;

        for (int i = 0; i < repetitions; i++) {
            indexSum += searcher.search(arr, target);
        }

        long endTime = System.nanoTime();


        if (indexSum == Integer.MIN_VALUE) {
            System.out.println("Impossible value: " + indexSum);
        }

        return (endTime - startTime) / repetitions;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 2000};

        System.out.println("=== Assignment 3: Sorting and Searching Algorithm Analysis System ===");
        System.out.println("Chosen algorithms:");
        System.out.println("Basic sorting: Insertion Sort");
        System.out.println("Advanced sorting: Merge Sort");
        System.out.println("Searching: Binary Search");

        for (int size : sizes) {
            System.out.println("\n==================================================");
            System.out.println("DATASET SIZE: " + size);

            int[] randomArray = sorter.generateRandomArray(size);

            int[] sortedArray = randomArray.clone();
            sorter.advancedSort(sortedArray);

            long basicRandomTime = measureSortTime(randomArray, "basic");
            long advancedRandomTime = measureSortTime(randomArray, "advanced");

            long basicSortedTime = measureSortTime(sortedArray, "basic");
            long advancedSortedTime = measureSortTime(sortedArray, "advanced");

            int existingTarget = sortedArray[sortedArray.length / 2];
            int missingTarget = -1;

            long binaryFoundTime = measureSearchTime(sortedArray, existingTarget);
            long binaryMissingTime = measureSearchTime(sortedArray, missingTarget);

            System.out.println("Insertion Sort on random array: " + basicRandomTime + " ns");
            System.out.println("Merge Sort on random array:     " + advancedRandomTime + " ns");
            System.out.println("Insertion Sort on sorted array: " + basicSortedTime + " ns");
            System.out.println("Merge Sort on sorted array:     " + advancedSortedTime + " ns");
            System.out.println("Binary Search (target found):   " + binaryFoundTime + " ns");
            System.out.println("Binary Search (target missing): " + binaryMissingTime + " ns");

            if (size == 10) {
                System.out.println("\n--- SAMPLE ARRAYS FOR SIZE 10 ---");

                int[] insertionSample = randomArray.clone();
                int[] mergeSample = randomArray.clone();

                sorter.basicSort(insertionSample);
                sorter.advancedSort(mergeSample);

                System.out.println("Original random array:");
                sorter.printArray(randomArray);

                System.out.println("Sorted by Insertion Sort:");
                sorter.printArray(insertionSample);

                System.out.println("Sorted by Merge Sort:");
                sorter.printArray(mergeSample);

                int foundIndex = searcher.search(sortedArray, existingTarget);
                System.out.println("Binary Search target " + existingTarget + " found at index: " + foundIndex);
            }
        }

        System.out.println("\nAll experiments completed successfully.");
    }

    private int getSortRepetitions(int size) {
        if (size <= 10) {
            return 1000;
        }
        if (size <= 100) {
            return 200;
        }
        if (size <= 1000) {
            return 20;
        }
        return 5;
    }

    private int getSearchRepetitions(int size) {
        if (size <= 10) {
            return 500000;
        }
        if (size <= 100) {
            return 300000;
        }
        if (size <= 1000) {
            return 200000;
        }
        return 100000;
    }
}