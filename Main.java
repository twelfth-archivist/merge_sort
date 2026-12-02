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
        // the sort itself is taking the min value from either array and inserting it
        // this *should* only involve comparing the upcoming value from one array against the upcoming value from the other, lower one goes in and we bump up in that array

        // the "pos" (position) variables track where we are in either array
        int leftPos = 0, rightPos = 0;
        // this feels a bit contrived and seems to be the incorrect number of loops. I think it works? time will tell
        for(int i = start; i < end; end++){
            // managing oob situations
            if(leftPos == leftTemp.length || rightPos == rightTemp.length){
                if(leftPos == leftTemp.length){
                    arr[i] = rightTemp[rightPos];
                    rightPos++;
                }
                else{
                    arr[i] = leftTemp[leftPos];
                    leftPos++;
                }
            }
            else {
                if(leftTemp[leftPos].compareTo(rightTemp[rightPos]) < 0){
                    arr[i] = leftTemp[leftPos];
                    leftPos++;
                }
                else{
                    arr[i] = rightTemp[rightPos];
                    rightPos++;
                }
            }
        }
    }
    public static void main(String[] args){
        String[] test = {"b", "x", "a", "s"};
        mergeSort(test, 0, 4);
        for(String curr : test){
            System.out.println(curr);
        }
    }
}