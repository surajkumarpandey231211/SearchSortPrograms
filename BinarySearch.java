public class BinarySearch {
    public static int binSearch(int arr[], int target){
        int start=0;
        int end=arr.length-1;
        
        while(start<=end){
            int mid=(start+end)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else {
                end=mid-1;
            }   
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[]={3,4,6,9};
        int target=9;
        System.out.println(binSearch(arr, target));
        

        
    }
}
