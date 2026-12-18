package DSA.stack;
import java.lang.reflect.Array;
import java.util.ArrayDeque;
public class stra {
    public static void main(String[]args){
        ArrayDeque<Integer>s1=new ArrayDeque<>();
        s1.push(897);
        s1.push(474);
        s1.push(895);
        s1.push(347);
        while(!s1.isEmpty()){
               System.out.print(s1.pop()+" ");
        }
    }
}
