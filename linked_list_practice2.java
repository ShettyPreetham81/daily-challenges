public class linked_list_practice2 {
    Node head;
    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    //add : first and last
    public void addFirst(String data) {
        Node newNode = new Node(data);
        if(head==null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    //last
    public void addLast (String data) {
        Node newNode = new Node(data);
        if(head == null){
            head=newNode;
            return;
        }
        else{
            Node temp = head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }

    //deletion at begining
    public void delBeg(){
        if(head==null){
            System.out.println("Empty");
            return;
        }
        Node temp = head;
        head = temp.next; //removed node will be collected by GC 
    }

    //delete at end
    public void delEnd(){
        if(head==null){
            System.out.println("Empty");
            return;
        }
        Node temp = head;
        Node prev=null;
        while( temp.next != null){
            prev=temp;
            temp=temp.next;
        }
        prev.next=null;
        //temp which is last element will be collected by GC
    }

    //print LL
    public void display(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while(temp.next!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
        System.out.println(temp.data);
    }
    public static void main(String[] args) {
        linked_list_practice2 list = new linked_list_practice2();
        list.addFirst("a");
        list.addFirst("b");
        list.addLast("g");
        list.addLast("k");
        //list.display();
        //list.delBeg();
        //list.delEnd();
        list.display();

    }
}
