import java.util.*;
public class DoubleLinkedList {

static class Node{
    int data;
    Node prev;
    Node next;
    Node(int data){
        this.data=data;
        this.prev=null;
        this.next=null;
    }
}
static class DLinkedList{
Node head;
Node tail;
void insertatfirst(int data){
     Node node=new Node(data);
     if(head==null){
        head=node;
        tail=node;
        return;
     }
     Node temp=head;
     node.next=temp;
    temp.prev=node;
    head=node;
}
void display(){
    if(head==null){
        System.out.println("empty");
        return;
    }
    Node curr=head;
    while(curr!=null){
        System.out.print(curr.data+" ->");
    curr=curr.next;
}
System.out.print("null");
System.out.println();
}
}
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        DLinkedList dll=new DLinkedList();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int n1=sc.nextInt();
        dll.insertatfirst(n1);
        }
 dll.display();
    }
}
