public class BubbleSort {
    public static void main(String[] args) {
        int arr[]={5,1,8,3,6,2};
        int n=arr.length;
        for(int j=0; j<n-1; j++){
            for(int i=0; i<n-j-1; i++){
    
            if(arr[i]>arr[i+1]){
                int tmp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=tmp;
            }
            
        }
        }
        for(Integer sort:arr){
            System.out.print(sort+" ");
        }
        
    }
}
