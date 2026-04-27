public class Experiment {

    Sorter sorter = new Sorter();
    Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type) {
        int[] copy = arr.clone();

        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }

        long end = System.nanoTime();

        return end - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();

        searcher.search(arr, target);

        long end = System.nanoTime();

        return end - start;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        for (int size : sizes) {
            System.out.println("\nArray size: " + size);

            int[] randomArr = sorter.generateRandomArray(size);
            int[] sortedArr = randomArr.clone();
            sorter.basicSort(sortedArr);

            System.out.println("Random array:");
            System.out.println("Bubble: " + measureSortTime(randomArr, "basic"));
            System.out.println("Merge: " + measureSortTime(randomArr, "advanced"));

            System.out.println("Sorted array:");
            System.out.println("Bubble: " + measureSortTime(sortedArr, "basic"));
            System.out.println("Merge: " + measureSortTime(sortedArr, "advanced"));

            int target = randomArr[size / 2];
            System.out.println("Search time: " + measureSearchTime(randomArr, target));
        }
    }
}