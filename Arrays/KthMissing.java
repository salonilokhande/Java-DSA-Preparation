class KthMissing{
    public static int findKthMissing(int arr[],int k)
    {
        for(int ele : arr)
        {
            if(ele<=k)k++;
            else break;
        }
        return k;
    }
     public static void main(String[] args){
        int[] arr = {4, 7, 9, 10};
        
        System.out.println(findKthMissing(arr, 3));
    }
}