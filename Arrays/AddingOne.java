import java.util.*;

class AddingOne{
    public static void main(String[] args) {
        int arr[]={9,9,9};
        ArrayList<Integer>list=new ArrayList<>();
        int carry=1;
        for(int i=arr.length-1;i>=0;i--)
        {
          if(arr[i]+carry <=9)
          {
            list.add(arr[i]+carry);
            carry=0;
          }
          else{
            list.add(0);
            carry=1;
          }
        }
        if(carry == 1)list.add(1);
        Collections.reverse(list);
        System.out.println(list);
    }
}