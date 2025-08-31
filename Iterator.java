import java.util.*;
class Iterator {
    
    private int numberOfEntries; 
    private static class Node{

        String mediaItem;
        Node next;
        Node prev;

        Node(String mediaItem){
            this.mediaItem = mediaItem;
            this.next = null;
            this.prev = null;
        }//Node
    }//static class
    private Node head;
    private Node tail;

    public Iterator(){
        head=null;
        tail=null;
        numberOfEntries=0;  
    }//Iterator()

    public boolean isEmpty() {
        return numberOfEntries==0;  
    }//isEmpty()

    public void addMediaItem(String mediaItem){

        Node newNode=new Node(mediaItem);
        if(isEmpty()){
            head=newNode;
            tail=newNode;
            head.prev=head;
            head.next=head;
        }//if
        else{
            tail.next=newNode;
            newNode.next=head;
            newNode.prev=tail;
            head.prev=newNode;
            tail=newNode;
        }//else
        numberOfEntries++;
    }//addMediaItem()

    public String removeMediaItem(String mediaItem){

        if(isEmpty()){
            return null;
        }//if
        else{
            Node curr=head;

            while(curr!=null){

                if(curr.mediaItem.equals(mediaItem)){
        
                    if(curr==head && curr==tail){
                        head=null;
                        tail=null;
                    }//if
                    else{
                        curr.prev.next=curr.next;
                        curr.next.prev=curr.prev;

                        if(curr==head){
                            head=curr.next;
                        }//if
                    }//else

 
                numberOfEntries--;
                return mediaItem;
                }//if
        
            curr=curr.next;
                if (curr==head){
                    break;
                }//if
            }//while
        return null;
        }//else
    }//removeMediaItem()

    public void display(){

        if(isEmpty()){
            System.out.println("List is Empty!");
        }//if
        else{
            Node curr=head;
            
            for(int i=0;i<numberOfEntries;i++){

                System.out.println(curr.mediaItem);
                curr=curr.next;
            }//for
            
        }//else
    }//display()


    public class listIterator{
        private Node current;
        private Node lastReturned;
        

        public listIterator() {
            this.current = head;
            this.lastReturned = null;
           
        }

        public boolean hasNext(){
            return  current != null && current.next !=head;
        }//hasNext()

        public String next(){
            
            if (!hasNext()){
                throw new NoSuchElementException("No more elements in the list");               
            }//if

            lastReturned = current;
            String mediaItem= current.mediaItem;
            current= current.next;
             
            return mediaItem; 
           
        }//next()

        public boolean hasPrevious(){
            return lastReturned != null && lastReturned.prev != head;
           
        }//hasPrevious()

        public String previous(){
            if (!hasPrevious()){
            throw new NoSuchElementException("No more elements in the list");
            }//if
            lastReturned = lastReturned.prev;
            current= lastReturned;
            return  lastReturned.mediaItem;
        }//previous()

        public void set(String mediaItem){

            if (lastReturned != null) {
                lastReturned.mediaItem= mediaItem;
                
            }//if
            else {
                throw new IllegalStateException("No element to set");
            }//else
           
        }//set()
    }//class



    public static void main(String[] args) {
        
        Iterator mediaList=new Iterator();
        listIterator iterator = mediaList.new listIterator();
        System.out.println("-------------------Adding items------------------");
        mediaList.addMediaItem("Song1");
        mediaList.addMediaItem("Movie4");
        mediaList.addMediaItem("Song3");
        mediaList.addMediaItem("Movie5");

        mediaList.display();

        System.out.println("----------Removing one item--------------");
        String removed=mediaList.removeMediaItem("Song3");
        System.out.println("Item Removed is: "+removed);
        System.out.println("After removing media list is: ");
        mediaList.display();

        System.out.println();
        
        System.out.println("Playing songs forward: ");
        iterator = mediaList.new listIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
            
        }//while
        
        
        System.out.println("Playing songs backward: ");
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
            
        }//while


        


    }//main
}//class
