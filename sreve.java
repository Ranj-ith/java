package DSA.stack;
import java.util.ArrayDeque;
import java.util.*;
public class sreve {
    public static void main(String[] args) {
         Scanner scan = new Scanner(System.in);
         System.out.print("Enter the String : ");
         String a =scan.nextLine();
         ArrayDeque<Character>sa=new ArrayDeque<>();

         for(int i=0;i<a.length();i++){
             sa.push(a.charAt(i));
         }
         String result="";
         while(!sa.isEmpty()){
             result=result+sa.pop();
         }
         System.out.print("String element : "+a+"\n");
        System.out.print(" reverse String  : "+result);

    }
}

