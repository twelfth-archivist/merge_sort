public class Main {
    public static void mergeSort(String[] arr, int start, int end){
        if(start + 1 == end){
            return;
        }
        int mid = (start + end) / 2;
        mergeSort(arr, start, mid);
        mergeSort(arr, mid, end);
        merge(arr, start, mid, end);
    }
    public static void merge(String[] arr, int start, int mid, int end){
        String[] leftTemp = new String[mid - start];
        String[] rightTemp = new String[end - mid];
        for(int i = start; i < mid; i++){
            leftTemp[i - start] = arr[i];
        }
        for(int i = mid; i < end; i++){
            rightTemp[i - mid] = arr[i];
        }
        int leftPos = 0, rightPos = 0;
        for(int i = start; i < end; i++){
            if(leftPos != leftTemp.length && rightPos != rightTemp.length){
                if(leftTemp[leftPos].compareTo(rightTemp[rightPos]) < 0){
                    arr[i] = leftTemp[leftPos];
                    leftPos++;
                }
                else{
                    arr[i] = rightTemp[rightPos];
                    rightPos++;
                }
            }
            else if(leftPos == leftTemp.length){
                arr[i] = rightTemp[rightPos];
                rightPos++;
            }
            else{
                arr[i] = leftTemp[leftPos];
                leftPos++;
            }
        }
    }
}
