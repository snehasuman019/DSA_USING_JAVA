import java.util.*;

public class LL{
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }
    static Node head = null;
    static void addAtTail(int d){
        Node newNode = new Node(d);
        if(head==null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = newNode;
    }
    static void printList(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    static Node reverseK(int k){
        Node temp = head;
        int count=0;
        Deque<Node> st = new LinkedList<>();
        while(temp!=null && count!=k){
            st.push(temp);
            temp = temp.next;
            count+=1;
        }
        
        head = st.pop();
        Node curr = head;
        while(!st.isEmpty()){
            curr.next = st.pop();
            curr = curr.next;
        }
        count=0;
        while(temp!=null ){
            st.push(temp);
            temp = temp.next;
            count+=1;

            if(count==k){
                while(!st.isEmpty()){
                    curr.next = st.pop();
                    count-=1;
                    curr = curr.next;
                }
            }
        }
        if(count<k){
            Deque<Node> st3 = new LinkedList<>();
            while(!st.isEmpty()){
                st3.push(st.pop());
            }
            while(!st3.isEmpty()){
                curr.next = st3.pop();
                count-=1;
                curr = curr.next;
            }
        }
        return head;
    }
    public static void main(String[] args) {
        addAtTail(10);
        addAtTail(20);
        addAtTail(30);
        addAtTail(40);
        addAtTail(50);
        addAtTail(60);
        addAtTail(70);

        printList();

        System.out.println();

        reverseK(3);
        printList();

    }
}