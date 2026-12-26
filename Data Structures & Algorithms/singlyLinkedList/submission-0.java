class ListNode{
    int val;
    ListNode next;

    // When you only want to create a node with a value and don't want
    // to point it to another node. Useful for creating the first node.
    public ListNode(int val){
        this.val = val;
        this.next = null;
    }

    // When you want to create a node with a value and want to point it 
    // to the next node.
    public ListNode(int val, ListNode next){
        this.val = val;
        this.next = next;
    }

}

class LinkedList {

    private ListNode head;
    private ListNode tail;

    // Constructor
    public LinkedList() {
        // Init the list with a 'dummy' node which makes
        // removing a node from the beginning of list easier.
        // This is not pointing anywhere.
        this.head = new ListNode(-1);
        this.tail = this.head;
    }

    public int get(int index) {
        // since head is a dummy node this will ignore the dummy node
        // and point to the next node of the dummy node.
        ListNode curr = head.next;
        int i = 0;
        while(curr != null){
            if(i == index){
                return curr.val;
            }
            i++;
            curr = curr.next;
        }
        return -1; // Index out of bounds.
    }

    public void insertHead(int val) {
        ListNode newNode = new ListNode(val);
        newNode.next = head.next;
        head.next = newNode;
        if(newNode.next == null){
            tail = newNode;
        }
    }

    public void insertTail(int val) {
        this.tail.next = new ListNode(val);
        this.tail = this.tail.next;
    }

    public boolean remove(int index) {
        ListNode curr = this.head;
        int i = 0;
        // stops one behind the node that needs to be removed.
        while(i < index && curr != null){
            i++;
            curr = curr.next;
        }


        if(curr != null && curr.next != null){
            if(curr.next == this.tail){
                this.tail = curr;
            }
            curr.next = curr.next.next;
            return true;
        }

        return false;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> res = new ArrayList<>();
        ListNode curr = this.head.next;
        while(curr != null){
            res.add(curr.val);
            curr = curr.next;
        }

        return res;
    }
}
