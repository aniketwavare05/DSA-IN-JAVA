import java.util.*;
public class duplicateChar {

public static void  DuplicateChar(String s){
    char[]  arr = s.toCharArray();
    Arrays.sort(arr);
    for (int i = 0; i < arr.length; i++) {
       int count  = 1;
       while(i + count < arr.length && arr[i] == arr[i+count]){
        count++;
       }
       if(count > 1){
           System.out.println("['"+arr[i]+"', "+count+"], ");
       }
      
      
       i += count-1;
    }
}
    public static void main(String[] args) {
        String s= "eeksforgeeks";
        DuplicateChar(s);
    }
}
