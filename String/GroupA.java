
// Group Anagram
import java.util.*;
public class GroupA {

public static List<List<String>> groupAnagram(String[] str){
   HashMap<String, List<String>> map = new HashMap<>(); 

       for(String  word : str) {
           char[] ch=word.toCharArray();
           Arrays.sort(ch);
        
           // convert back to String(key)
           String key = new String(ch);
           if(!map.containsKey(key)){
            map.put(key, new ArrayList<>());
           }
           map.get(key).add(word);
       }
       return new ArrayList<>(map.values());
}
    public static void main(String[] args) {
       String str[]={"eat","tea","tan","ate","nat","bat"};
       System.out.println(groupAnagram(str));
    }
}
