import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sorting {

    public static void selectionSort(int arr[]) {
        int n = arr.length;
        for (int i = 0; i <= n - 2; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            if (min != i) {
                int t = arr[i];
                arr[i] = arr[min];
                arr[min] = t;
            }
        }
    }

    public static void bubbleSort(int arr[]) {
        int n = arr.length;
        for (int i = n - 1; i >= 0; i--) {
            int swaps = 0;
            for (int j = 0; j <= i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = t;
                    swaps = 1;
                }
                if (swaps == 0) {           // Optimization : if no swaps are made, the array is already sorted
                    break;
                }
            }
        }
    }
    public static void insertionSort(int arr[]) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int j = i;
            while (j > 0 && arr[j] < arr[j - 1]) {
                int t = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = t;
                j--;
            }
        }
    }
    public static void mergeSort(int arr[], int low, int high) {
        if (low == high) {
            return;
        }
        int mid = (low + high) / 2;
        mergeSort(arr, low, mid);
        mergeSort(arr, mid + 1, high);
        merge(arr, low, mid, high);
    }
    public static void merge(int arr[], int low, int mid, int high) {
        int left = low;
        int right = high;
        List<Integer> list = new ArrayList<>();
        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) {
                list.add(arr[left++]);
            } else {
                list.add(arr[right++]);
            }
        }
        while (left <= mid) {
            list.add(arr[left++]);
        }
        while (right <= high) {
            list.add(arr[right++]);
        }
        for (int i = low; i <= high; i++) {
            arr[i] = list.get(i - low);
        }
    }
    public static void quickSort(int arr[], int l, int h) {
        if (l < h) {
            int p = partition(arr, l, h);
            quickSort(arr, l, p - 1);
            quickSort(arr, p + 1, h);
        }
    }
    public static int partition(int arr[], int l, int h) {
        int pivot = arr[l];
        int i = l;
        int j = h;
        while (i < j) {
            while (i <= h - 1 && arr[i] <= pivot)
                i++;
            while (j >= l + 1 && arr[j] > pivot)
                j--;
            if (i < j)
                swap(arr, i, j);
        }
        swap(arr, l, j);
        return j;
    }
    public static void swap(int arr[], int i, int j) {
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter the element at index " + i + " : ");
            arr[i] = sc.nextInt();
        }
        quickSort(arr, 0, n - 1);
        int maxi = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
            maxi = Math.max(maxi, arr[i]);
        }
        System.out.println();
        System.out.println("The highest number in the array is : " + maxi);
    }
}
