import java.util.HashSet;

class Duplicate{
    public static void main(String[] args) {
        int arr[]={1,2,2,3,4,4,5,6,6,7,7,8};

        HashSet <Integer>seen=new HashSet<>();
        HashSet <Integer>duplicates = new HashSet<>();

        for(int i=0;i<arr.length;i++)
        {
            if(!seen.add(arr[i]))
            {
                duplicates.add(arr[i]);
            }
        }
        System.out.println(duplicates);
    }
}