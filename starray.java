package DSA.stack;
import java.util.Scanner;
class hello{
    Scanner scan=new Scanner(System.in);
    int n=scan.nextInt();
    int size=n;
    int stack[]=new int[n];
    int top=-1;
    void push(int x) {
        if (top == size - 1) {
            System.out.print("stack is full\n");
        } else {
            top++;
            stack[top] = x;
        }
    }
    void pop(){
           System.out.println();
            if(top==-1){
                System.out.print("stack empty\n");
            }
            else{
                System.out.print(stack[top] + " removed\n");
                top--;
            }
        }
    void peek(){
        if(top==-1){
            System.out.print("stack empty\n");
        }
        else{
            System.out.print(stack[top] + "Top element !\n");
        }
    }
    void display() {
        if(top == -1) {
            System.out.println("Stack is empty");
        }
        else {
            for(int i = top; i >= 0; i--) {
                System.out.print(stack[i] + " ");
            }
        }
    }
}
public class starray{
    public static void main(String[] args){
        hello s1=new hello();
        s1.push(23);
        s1.push(34);
        s1.push(73);
        s1.push(9);
        s1.display();
        s1.pop();
        s1.peek();
        s1.display();
    }
}
