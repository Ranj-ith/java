package DSA.stack;
import java.util.ArrayDeque;
public class adq {
    public static void main(String [] args){
        ArrayDeque<Integer>r1=new ArrayDeque<>();
        r1.push(642);
        r1.push(316);
        r1.push(654);
        System.out.print("element :"+r1+"\n");
        r1.pop();
        System.out.print("top element :"+r1.peek()+"\n");
        System.out.print("Array is :"+r1.isEmpty()+"\n");
        System.out.print("Array size:"+r1.size()+"\n");
        for(int num:r1){
            System.out.print(num+" ");
        }
    }

}
