package ch5queTest;

public class linkedque<T> {

    private node<T> head, tail;
        private int count;

        linkedque() {
            head = null;
            tail = null;
            count = 0;
        }

        //enqueue
        public void enqueue(T elements){
            node<T> node = new node<>(elements);
            if(isEmpty()){
                head =node;
                tail = node;
            }
            else{
                tail.setNexet(node);
                tail = node;
            }
            count++;
        }

        //dequeue
        public T dequeue(){
            if(isEmpty())
                return null;
            T removed = head.getElements();
            head = head.getNexet();
            count--;
            if(isEmpty())
                tail = null;
            return removed;
        }
        // first element
        public T first() {
            if (isEmpty())
                return null;
            return head.getElements();
        }
        // last element
        public T last() {
            if (isEmpty())
                return null;
            return tail.getElements();
        }

        // isempty
        public boolean isEmpty() {
            return count == 0;
        }

        //size
        public int size() {
            return count;
        }
        //display
        public void display(){
            if(isEmpty())
                return;
            node<T> currentAddress = head;
            while (currentAddress != null){
                System.out.println(currentAddress.getElements());
                currentAddress = currentAddress.getNexet();
            }
        }

        //clear
        public void clear(){
            head    = null;
            tail = null;
            count=0;
            System.out.println("cleared!");
        }
    }


