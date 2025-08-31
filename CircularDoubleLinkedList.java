import java.util.*;
class CircularDoubleLinkedList {
	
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

	public CircularDoubleLinkedList(){
		head=null;
        tail=null;
        numberOfEntries=0;  
    }//CircularDoubleLinkedList()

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

    public static void main(String[] args) {
        
   
        CircularDoubleLinkedList mediaList=new CircularDoubleLinkedList();
       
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

    }//main
    
    }//class




