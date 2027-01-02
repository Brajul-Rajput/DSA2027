

package BINARYSEARCH;

public class question3 {

    public static void main(String[] args) {

        int arr[] = {2,2,4,5,7,11,15,17,19,22,25};
        int arr2[] = {34,31,23,20,18,15,12,11,9,5,2};

        System.out.println(orderAgnostic(arr, 17));
        System.out.println(orderAgnostic(arr2, 9));
    }

    public static int binarysearchincre(int arr[], int target) {

        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {

            int mid = s + (e - s) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            else if (arr[mid] < target) {
                s = mid + 1;
            }
            else {
                e = mid - 1;
            }
        }

        return -1;
    }

    public static int binarysearchdecre(int arr[], int target) {

        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {

            int mid = s + (e - s) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            else if (arr[mid] < target) {
                e = mid - 1;
            }
            else {
                s = mid + 1;
            }
        }

        return -1;
    }

    public static int orderAgnostic(int arr[], int target) {

        int s = 0;
        int e = arr.length - 1;

        if (arr[s] < arr[e]) {
            return binarysearchincre(arr, target);
        }
        else {
            return binarysearchdecre(arr, target);
        }
    }
}
