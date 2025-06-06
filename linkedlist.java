

public class linkedlist {
    public class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data){
        Node newnode=new Node(data);
        size++;
        if(head==null){
            head=tail=newnode;
            return;
            
        }

        newnode.next=head;
        head=newnode;
    }

    public void addlast(int data){
        Node newnode=new Node(data);
        size++;
        if(head==null){
            head=tail=newnode;
            return;
        }

        tail.next=newnode;
        tail=newnode;
    }

    public void add(int idx,int data){
        if(idx==0){
            addFirst(data);
            return;
        }
        Node newnode=new Node(data);
        

        Node temp=head;
        int i=0;

        while(i<idx-1){
            if(temp.next==null){
                System.out.println("Index not found");
                return;            
            }

            temp=temp.next;
            i++;

        }

        newnode.next=temp.next;
        temp.next=newnode;
        if(temp==tail){
            tail=newnode;
        }
        size++;
    }

    public int removefirst(){
        if(size==0){
            System.out.println("LL is Empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        int val= head.data;
        head=head.next;
        size--;
        return val;
    }

    public int removelast(){
        if(size==0){
            System.out.println("LL is Empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }

        Node prev=head;

        for(int i=0;i<size-2;i++){
            prev=prev.next;
        }
        int val=prev.next.data;
        prev.next=null;
        tail=prev;
        size--;
        return val;

    }

    public int itrsearch(int key){
        Node temp=head;
        int i=0;

        while(temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;
    }

    public int helper(Node head,int key){
        if(head==null){
            return -1;
        }
        if(head.data==key){
            return 0;
        }

        int idx=helper(head.next, key);
        if(idx==-1){
            return -1;
        }

        return idx+1;

    }

    public int recsearch(int key){
        return helper(head,key);
    }

    public void reverse(){
        Node prev=null;
        Node curr=tail=head;
        Node next;


        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        head=prev;
    }

    public void deletefromend(int n){
        int size=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next;
            size++;
        }

        if(n==size){
            head=head.next;
            if (head == null) {
                tail = null; // if list becomes empty
            }
            return;
        }

        //size-n from first

        int i=1;
        int itofind=size-n;
        Node prev=head;

        while(i<itofind){
            prev=prev.next;
            i++;
        }

        if (prev.next == tail) {
            tail = prev;
        }

        prev.next=prev.next.next;
    }

    public Node FindMid(Node head){
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;

        }
        return slow;
    }

    public boolean checkpalindrome(){
        if(head==null||head.next==null){
            return true;
        }
        //step-1 find mid
        Node midnode=FindMid(head);

        //step-2 reverse 2nd half
        Node prev=null;
        Node curr=midnode;
        Node next;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        //step 3 check left half & right half

        Node right=prev;
        Node left=head;

        while(right!=null){
            if(left.data!=right.data){
                return false;
            }
            left=left.next;
            right=right.next;
        }
        return true;
    }

    public void printll(){

        if(head==null){
            System.out.println("List is Empty");
            return;
        }
        Node temp=head;

        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        
        linkedlist ll=new linkedlist();
        // ll.removefirst();
        // ll.printll();
        // ll.addFirst(1);
        // ll.addFirst(2);
        // ll.printll();
        // ll.addlast(3);
        // ll.printll();
        // ll.add(3,4);
        // ll.printll();
        // ll.removefirst();
        // ll.printll();
        // ll.removelast();
        // ll.printll();
        // System.out.println("size="+size);
        // System.out.println("tail node ="+tail.data);
        // // System.out.println(ll.itrsearch(5));
        // // System.out.println(ll.itrsearch(3));
        // // System.out.println(ll.recsearch(5));
        // // System.out.println(ll.recsearch(3));
        // ll.reverse();
        // ll.printll();
        // System.out.println(tail.data+" "+head.data);
        // ll.deletefromend(1);
        // ll.printll();
        // System.out.println(tail.data+" "+head.data);
        // ll.deletefromend(1);
        // ll.printll();

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.printll();
        System.out.println(ll.checkpalindrome());



    }
}
