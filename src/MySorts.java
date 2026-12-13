// Quicksort and mergesort implementations from CSE 205 (MyQuickSort and
// MyMergeSort assignments), combined into one class for this project.
public class MySorts {
   // implement your quicksort algorithm below
   public static void quicksort(IList<Integer> list) {
    if (list == null || list.size() <= 1) {
        return;
    }
    quicksortHelper(list, 0, list.size() - 1);
   }

   private static void quicksortHelper(IList<Integer> list, int lowerBound, int upperBound) {
    if (lowerBound < upperBound) {
        int pivot = partition(list, lowerBound, upperBound);
        quicksortHelper(list,lowerBound, pivot - 1);
        quicksortHelper(list, pivot + 1, upperBound);
    }
   }

   private static int partition(IList<Integer> list, int lowerBound, int upperBound) {
    int pivot = list.get(upperBound);
    int i = lowerBound - 1;

    for (int j = lowerBound; j < upperBound; j++) {
        if (list.get(j) <= pivot) {
            i++;
            swap(list, i, j);
        }
    }
    swap(list, i + 1, upperBound);
    return i + 1;

   }

   private static void swap(IList<Integer> list, int index1, int index2) {
    Integer temp = list.get(index1);
    list.set(index1, list.get(index2));
    list.set(index2, temp);
   }

    public static void mergesort(IList<Integer> list) {
        if (list == null ||  list.size() <= 1) {
            return;
        }

        IList<Integer> sorted = mergesortHelper(list);

        for (int i = 0; i < sorted.size(); i++){
            list.set(i, sorted.get(i));
        }

    }


    private static IList<Integer> mergesortHelper(IList<Integer> list){
        if (list.size() <= 1) {
            return list;
        }

        IList<Integer> left = getLeftHalf(list);
        IList<Integer> right = getRightHalf(list);

        left = mergesortHelper(left);
        right = mergesortHelper(right);

        return merge(left, right);
    }


    private static IList<Integer> getLeftHalf(IList <Integer> list){
        IList<Integer> left = new SortableArrayList<>();
        int mid = list.size() / 2;

        for (int i = 0; i < mid; i++) {
            left.add(list.get(i));
        }
        return left;
    }

    private static IList<Integer> getRightHalf(IList<Integer> list){
        IList<Integer> right = new SortableArrayList<>();
        int mid = list.size() / 2;

        for (int i = mid; i < list.size(); i++){
            right.add(list.get(i));
        }

        return right;

    }

    private static IList<Integer> merge(IList<Integer> list1, IList<Integer> list2){
        IList<Integer> merged = new SortableArrayList<>();
        int i = 0;
        int j = 0;

        while (i < list1.size() && j < list2.size()){
            if (list1.get(i) < list2.get(j)) {
                merged.add(list1.get(i));
                i++;
            } else {
                merged.add(list2.get(j));
                j++;
            }
        }

        while (i < list1.size()) {
            merged.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            merged.add(list2.get(j));
            j++;
        }

        return merged;

    }
}
