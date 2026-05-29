public class LiniarSearch {
    public static void main(String[] args) {
        int arr[]={5,2,1,7,3,9};
        int target=1;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==target){
              System.out.println("Index of target value is : "+i);
            } 
        } 
    }
}
