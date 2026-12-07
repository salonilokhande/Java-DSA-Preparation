public class Seperate0and1 {
    public static void main(String[]args)
    {
        int arr[]={0,1,1,0,1,0,1,0};
        int start=0;
        int end=arr.length-1;
        while(start<end)
        {
            if(arr[start]==1)start++;
            else if(arr[end]==0)end--;
            else if(arr[start]==0 && arr[end]==1){
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;
            }
        }
        for(int ele:arr)
        {
            System.out.print(ele+" ");
        }
    }
}
