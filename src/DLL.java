import java.util.*;
class Node1{
    Node1 next;
    Node1 prev;
    int val;
    Node1(int val){
        this.val=val;
        this.prev=null;
        this.next=null;
    }
}
class DLL1{
    Node1 head;
    public void insertFirst(int val){
        Node1 new_node=new Node1(val);
        if(head==null){
            head=new_node;
            return;
        }
        new_node.next=head;
        new_node.prev=null;
        head.prev=new_node;
        head=new_node;

    }
    public void insertLast(int val){
        Node1 new_node=new Node1(val);
        if(head==null){
            head=new_node;
            return;
        }
        Node1 temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=new_node;
        new_node.prev=temp;
        new_node.next=null;
    }
    public void display(){
        Node1 temp=head;
        while(temp!=null){
            System.out.print(temp.val+" <-> ");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public void insertPos(int val,int ind){
        Node1 new_node=new Node1(val);
        Node1 temp=head;
        for(int i=0;i<ind-2 && temp.next!=null;i++){
            temp=temp.next;
        }

        new_node.prev=temp;
        new_node.next=temp.next;
        temp.next=new_node;
        if(new_node.next!=null){
            new_node.next.prev=new_node;
        }


    }
    public void deleteFirst(){
        if(head==null){
            return;
        }
        head=head.next;

        head.prev = null;

    }
    public void deleteLast(){
        Node1 temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;


    }
    public void deletePos(int ind){
        Node1 temp=head;
        for(int i=0;i<ind-2 && temp.next!=null ;i++){
            temp=temp.next;
        }

        temp.next=temp.next.next;

    }
    public void displayReverse(){
        if(head==null){
            return;
        }
        Node1 temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        while(temp!=null){
            System.out.print(temp.val+" <-> ");
            temp=temp.prev;
        }
        System.out.print("null");

    }
}


public class DLL {
    public static void main(String[] args){
        DLL1 dll=new DLL1();

        dll.insertFirst(4);
        dll.insertFirst(3);
        dll.insertFirst(2);
        dll.insertFirst(1);
        System.out.println("Inserting first:");
        dll.display();
        dll.insertLast(5);
        System.out.println("Inserting last:");
        dll.display();
        dll.insertPos(2,3);
        System.out.println("Inserting at position:");
        dll.display();
        dll.deleteFirst();
        System.out.println("Deleting first:");
        dll.display();
        dll.deleteLast();
        System.out.println("Deleting last element");
        dll.display();
        dll.deletePos(3);
        System.out.println("Delete at position 3:");
        dll.display();
        System.out.println("Display reverse:");
        dll.displayReverse();


    }


}
