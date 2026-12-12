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

    //print LL
    public void display(){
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
        list.display();
    }
}
