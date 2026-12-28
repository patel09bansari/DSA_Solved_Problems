class Solution {
    public void quickSort(int[] arr, int low, int high) {
        if(low >= high){
            return;
        }
        int pivot = partition(arr, low, high);
        quickSort(arr, low, pivot-1);
        quickSort(arr, pivot+1, high);
    }
        
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
         for(int j=low; j<=high; j++) {
                if(arr[j]<pivot) {
                    i++;
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
    }
                     i++;
                    int temp = arr[i];
                    arr[i] = arr[high];
                    arr[high] = temp;
                    
                    return i;
}
}