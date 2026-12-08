class LastOccurance{
    public static void main(String[] args) {
        int arr[]={1,2,3,3,4,5,5,6,6,7};
        int n=arr.length;
        int start=0;
        int last=n-1;
        int idx=-1;
        int target=6;
        while (start<=last) {
            int mid=start+(last-start)/2;
            if(arr[mid]<target)
            {
                start=mid+1;
            }
            else if(arr[mid]>target)
            {
                last=mid-1;
            }
            else{
                idx=mid;
            start=mid+1;
            }
            
        }
        System.out.println(idx);
    }
}