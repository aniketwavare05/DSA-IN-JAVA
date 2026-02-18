
// Valid Paranthesis 

import java.util.Stack;
public class validparanthesis {

    public static boolean validP(String str){
       Stack<Character> a = new Stack<>();
       for (int i = 0; i < str.length(); i++) {
          char ch = str.charAt(i);
          
          if(ch == '(' || ch == '{' || ch == '['){
            a.push(ch);
          }else{
            if(a.isEmpty()){
                return false;
            }
            if((a.peek() == '(' && ch == ')') || 
              (a.peek() == '{' && ch == '}') ||
              (a.peek() == '[' && ch == ']')){
                a.pop();
              }
              else{
                return false;
            }
          }
       } return a.isEmpty();
    }
    public static void main(String[] args) {
        String str = "()[]{}";
        System.out.println(validP(str));
    }
}
