import java.util.*;
class Node2{
    int val;
    Node2 next;
    Node2(int val){
        this.val=val;
        this.next=null;
    }


}
class CLL{
    Node2 head;
    public void insertEnd(int val){
        Node2 newnode=new Node2(val);
        if(head==null){
            head=newnode;
            newnode.next=head;
            return;
        }
        Node2 temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }

        newnode.next=head;
        temp.next=newnode;


    }
    public void insertBeginning(int val){
        Node2 newnode=new Node2(val);
        if(head==null){
            head=newnode;
            newnode.next=head;
            return;
        }
        Node2 temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }

        newnode.next=head;
        temp.next=newnode;
        head=newnode;




    }
    public void insertPos(int val,int pos){
        if(pos<=1 || head==null){
            insertBeginning(val);
            return;
        }
        Node2 temp=head;
        Node2 new_node=new Node2(val);
        for(int i=0;i<pos-2 && temp.next!=head;i++){
            temp=temp.next;
        }

        new_node.next=temp.next;
        temp.next=new_node;

    }
    public void deletePos(int pos){
        if(pos<=1 && head==null){
            return;
        }
        Node2 temp=head;
        for(int i=0;i<pos-2 && temp.next!=head;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;

    }
    public void deleteBeginning(){
        if(head==null){
            return;
        }
        Node2 temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=head.next;
        head=head.next;

    }
    public void deleteAtEnd(){
        if(head==null){
            return;
        }
        if(head.next==head){
            head=null;
            return;
        }
        Node2 temp=head;
        while(temp.next.next!=head){
            temp=temp.next;

        }
        temp.next=head;

    }

    public void display(){
        Node2 temp=head;
        if(head==null){
            return;
        }
        do{
            System.out.print(temp.val+" -> ");
            temp=temp.next;
        }while(temp!=head);
        System.out.println("Head");
    }
    public static void main(String[] args){
        CLL cll=new CLL();
        cll.insertBeginning(4);
        System.out.println("Insert at Beginning:");
        cll.display();
        cll.insertBeginning(3);
        System.out.println("Insert at Beginning:");
        cll.display();
        cll.insertEnd(5);
        System.out.println("Insert at end:");
        cll.display();



        cll.insertEnd(6);
        System.out.println("Insert at end:");
        cll.display();
        cll.insertEnd(11);
        System.out.println("Insert at end:");
        cll.display();
        cll.insertEnd(8);
        System.out.println("Insert at end:");
        cll.display();
        cll.insertPos(7,5);
        System.out.println("Insert at position 5:");
        cll.display();
        cll.deletePos(6);
        System.out.println("Delete at position 6:");
        cll.display();
        cll.deleteBeginning();
        System.out.println("Delete at Beginning:");
        cll.display();
        cll.deleteAtEnd();
        System.out.println("Delete at end:");
        cll.display();

    }
}