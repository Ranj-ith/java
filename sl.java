package DSA.stack;
class stack {
    class node {
        int data;
        node next;

        node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    node top = null;

    void push(int x) {
        node n = new node(x);
        n.next = top;
        top = n;
    }

    void pop() {
        if (top == null) {
            System.out.print("Stack is empty :" + "\n");
        } else {
            System.out.print(top.data + " removed" + "\n");
            top = top.next;
        }
    }

    void peek() {
        if (top == null) {
            System.out.print("Stack is empty :" + "\n");
        } else {
            System.out.print(top.data +" Top element"+ "\n");
        }
    }

    void display() {
        if (top == null) {
            System.out.print("Stack is empty :" + "\n");
        } else {
            node temp = top;
            while (temp!= null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
        } System.out.println();
    }
}
public class sl{
public static void main(String[] args){
           stack s=new stack();
           s.push(24);
           s.push(23);
           s.push(84);
           s.push(95);
           s.push(82);
           s.push(42);
           s.display();
           s.pop();
           s.pop();
           s.peek();
           s.display();
}
}
