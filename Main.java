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
/* Wall of comments - This code does work, but the following explains how and why it works in order for things to make more sense.
mergeSort method - This is simple. Set up the base case, calculate a midpoint, then make all the relevant method calls.
merge method - I will be going by groups of lines for this.
12-19 - Makes two temp arrays for the left and right sides of the range, then fills them out.
20 - Since the left and right halves are already sorted by themselves, we just need to pick the next shortest element from either array, and the pos variables track where we're at.
21 - You're supposed to use while loops and to have five loops in total, but here I never used a while loop and have only three loops. I went this way because it felt the most natural.
22-31 - Compares the upcoming value from both arrays, then inserts the lower of the two and advances the array it was in.
32-39 - This is a failsafe in the case we reach the end of either loop. The two loops I skipped were supposed to fulfill this purpose.
*/
