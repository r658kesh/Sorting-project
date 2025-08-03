public class Main {
    public static void main(String[] args) {
        BubbleSort bs =new BubbleSort();
        int[] arr={10,11,3,2,4};
        bs.bubbleSort(arr);
        bs.printArray(arr);

        int[] array={33,3,4,13,1};
        SelectionSort.selectionSort(array);
        SelectionSort.printArray(array);
        System.out.println();
        int[] a1={11,2,4,15,3,5};
        InsertionSort.insertionSort(a1);
        InsertionSort.printArray(a1);

        System.out.println();
        int[] aa={10,3,2,5,8,4,3,1,2,9,7,8};
        MergeSort.mergeSort(aa,0,aa.length-1);
        MergeSort.printArray(aa);

    }
}