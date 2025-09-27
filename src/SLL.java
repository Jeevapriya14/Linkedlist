class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
        this.next=null;

    }
}
class SLL1{
    Node head;
    public void insertFirst(int val){

        Node new_node=new Node(val);
        new_node.next=head;
        head=new_node;


    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" -> ");
            temp=temp.next;
        }
        System.out.print("null");
        System.out.println();
    }
    public void insertLast(int val){
        Node new_node=new Node(val);
        if(head==null){
            head=new_node;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=new_node;


    }
    public void insertPos(int val,int ind){
        Node temp=head;
        Node new_node=new Node(val);
        if(ind<=0 || head==null){
            new_node.next=null;
            head=new_node;
            return;
        }
        for(int i=0;i<ind-2 && temp.next!=null ;i++) {
            temp = temp.next;
        }
        new_node.next=temp.next;
        temp.next=new_node;
    }
    public void deleteFirst(){
        head=head.next;
    }
    public void deleteLast(){
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;

    }
    public void deletePos(int ind){
        Node temp=head;
        for(int i=0;i<ind-2 && temp.next!=null ;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    public void reverse(){
        Node prev=null;
        Node curr=head;
        Node next=curr.next;
        while(curr!=null){
            curr.next=prev;
            prev=curr;
            curr=next;
            if(next!=null){
                next=next.next;
            }
        }
        System.out.print(prev);
    }

}
public class SLL{
    public static void main(String[] args){
        SLL1 sll=new SLL1();
        sll.insertFirst(1);
        sll.insertFirst(2);
        sll.insertFirst(3);
        System.out.println("Inserting first:");
        sll.display();
        sll.insertLast(5);
        sll.insertLast(10);
        System.out.println("Inserting last:");
        sll.display();
        sll.insertPos(20,3);
        System.out.println("Inserting at position 3:");

        sll.display();

        sll.deleteFirst();
        System.out.println("Deleting at first:");
        sll.display();

        sll.deleteLast();
        System.out.println("Deleting at last:");
        sll.display();
        sll.deletePos(3);
        System.out.println("Deleting at pos 3:");
        sll.display();
        sll.reverse();
        System.out.println("Reversal:");
        sll.display();

    }

}
