class MyLinkedList {

    List<Integer> linkedList;

    public MyLinkedList() {
        linkedList = new LinkedList<>();
    }
    
    public int get(int index) {
        try{
            return linkedList.get(index);
        }  
        catch(Exception e){
            return -1;
        }
    }
    
    public void addAtHead(int val) {
        linkedList.addFirst(val);
        return;
    }
    
    public void addAtTail(int val) {
        linkedList.addLast(val);
        return;
    }
    
    public void addAtIndex(int index, int val) {
        linkedList.add(index,val);
        return;
    }
    
    public void deleteAtIndex(int index) {
        try{
        linkedList.remove(index);
        }
        finally{
            return;
        }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */