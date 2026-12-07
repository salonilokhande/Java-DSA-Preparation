public class RotateArray {
    public static void reverse(int arr[],int start,int end){
        

        while(start<end)
        {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    public static void rotate(int arr[],int k)
    {
        int n=arr.length;
        if(arr.length == 0)return;
        k=k%arr.length;
        if(k==0)return;
        else if(k<0) k=k+arr.length;

        
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);
    }
    public static void main(String[]args){
        int arr[]={1,2,3,4,5,6,7};
        rotate(arr,3);
        for(int ele:arr)
        {
            System.out.print(ele+" ");
        }
    } 
}
