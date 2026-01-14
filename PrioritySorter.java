public class PrioritySorter {

    public <T> void insertionSort(Package<T>[] packages) {
        int n = packages.length;
        for (int i = 1; i < n; i++) {
            Package<T> key = packages[i];
            int j = i - 1;

            while (j >= 0 && packages[j].getPriority() > key.getPriority()) {
                packages[j + 1] = packages[j];
                j = j - 1;
            }
            packages[j + 1] = key;
        }
    }

    public <T> void selectionSort(Package<T>[] packages) {
        int n = packages.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (packages[j].getPriority() < packages[minIndex].getPriority()) {
                    minIndex = j;
                }
            }
            // Swap
            Package<T> temp = packages[minIndex];
            packages[minIndex] = packages[i];
            packages[i] = temp;
        }
    }
}