package DSA.stack;
import java.util.ArrayDeque;
import java.util.*;
public class spar {
    public static void main(String[] args){
        ArrayDeque<Character> sa=new ArrayDeque<>();
        String na="{({}[])}";
        boolean va=true;
        for(int i=0;i<na.length();i++){
            char c =na.charAt(i);
            if (c == '(' || c =='{' || c=='[') {
                sa.push(c);
            }else{
                if(sa.isEmpty()){
                    va=false;
                    break;
                }
                char top=sa.pop();
                if(c==')'&&top!='('|| c=='}'&&top!='{'||c==']'&&top!='['){
                    va=false;
                    break;
                }
            }
        }
        if(!sa.isEmpty()){
            va=false;
        }
        System.out.print(va);
    }
}
