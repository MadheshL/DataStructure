////package linear;
////class DubNode{
////	int data;
////	DubNode prev,next;
////	public DubNode(int data) {
////		this.data=data;
////		prev=next=null;
////	}
////}
////class DubMethods{
////	static DubNode head,tail;
////	public static void insertAtBeg(int data) {
////		DubNode node=new DubNode(data);
////		if(head==null  && tail==null) {
////			head=node;
////			tail=node;
////		}
////		else {
////			node.next=head;
////			head.prev=node;
////			head=node;
////		}
////	}
////	public static void insertAtEnd(int data) {
////		DubNode node=new DubNode(data);
////		if(head==null  && tail==null) {
////	
////			
////		}
////		else {
////			node.next=tail;
////			tail.next=node;
////			tail=node;
////		}
////	}
////	public static void deleteAtBeg(int data) {
////		DubNode node=new DubNode(data);
////		if(head==null  && tail==null) {
////			head=node;
////			tail=node;
////		}
////		else {
////			node.next=head;
////			head.prev=node;
////			head=null;
////		}
////	}
////public static void deleteAtEnd(int data) {
////	DubNode node=new DubNode(data);
////	if(head==null  && tail==null) {
////		
////		
////	}
////	else {
////		node.next=tail;
////		tail.next=node;
////		tail=null;
////	}
////}
////public static void eg() {
////	DubNode temp=head;
////	while(temp!=null) {
////		System.out.println(temp.data+" ");
////		temp=temp.next;
////	}
////}
////}
////public class DobLinkedList extends DubMethods {
////	public static void main (String[] args) {
////		insertAtBeg(3);
////		insertAtBeg(4);
//////		insertAtEnd(5);
//////		insertAtEnd(4);
////		deleteAtBeg(3);
////		eg();
////	}
////}
////
////
////
////
////
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
////
////package linear;
////class DubNode{
////	int data;
////	DubNode prev,next;
////	public DubNode(int data) {
////		this.data=data;
////		prev=next=null;
////	}
////}
////class DubMethods{
////	static DubNode head,tail;
////	public static void deleteAtBeg(int data) {
////		DubNode node=new DubNode(data);
////		if(head==null  && tail==null) {
////			head=node;
////			tail=node;
////		}
////		else {
////			node.next=head;
////			head.prev=node;
////			head=null;
////		}
////	}
////	
////	
////	
////	public static void deleteAtEnd(int data) {
////		DubNode node=new DubNode(data);
////		if(head==null  && tail==null) {
////		 
////		}
////		else {
////			node.next=tail;
////			tail.next=node;
////			tail=null;
////
////		}
////	}
////	public static void eg() {
////		DubNode temp=head;
////		while(temp!=null) {
////			System.out.println(temp.data+" ");
////			temp=temp.next;
////			
////		}
////	}
////}
////public class DobLinkedList extends DubMethods {
////	public static void main (String[] args) {
//////		deleteAtBeg(3);
//////		deleteAtEnd(5);
//////		deleteAtEnd(4);
////		eg();
////	}
////
////}
//package linear;
//class Node {
//	int data;
//	Node prev;
//	Node next;
//	public Node(int data) {
//		this.data = data;
//		this.prev = null;
//		this.next = null;
//	}
//}
//class Method {
//	static Node head ,tail= null;
//	public static void insertAtBeg(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			tail=head;
//			return;
//		}
//		newnode.next = head;
//		head.prev=newnode;
//		head = newnode;
//	}
//	public static void insertAtEnd(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			tail=head;
//			return;
//		}
//		tail.next=newnode;
//		newnode.prev = tail;
//		tail=newnode;
//	}
//	public static void insertAtPos(int data,int pos) {
//		Node newnode = new Node(data);
//		if (pos==1) {
//			insertAtBeg(data);
//			return;
//		}
//		Node temp=head;
//		for(int i=1;i<pos-1;i++) {
//			temp=temp.next;
//		}
//		newnode.next=temp.next;
//		temp.next=newnode;
//		newnode.prev=temp;
//		newnode.next.prev=newnode;
//	}
//	public static void display() {
//		if(head==null) {
//			System.out.println("It is empty");
//		}
//		Node temp=head;
//		while(temp!=tail) {
//			System.out.print(temp.data+" -> ");
//			temp=temp.next;
//		}
//		System.out.println("null");
//	}
//	public static void delAtBeg() {
//		if (head!=null) {
//			head=head.next;
//			return;
//		}
//		System.out.println("It is empty");
//	}
//	public static void delAtPos(int pos) {
//		Node temp=head;
//		if (pos==1) {
//			delAtBeg();
//			return;
//		}
//		for(int i=1;i<pos-1;i++) {
//			temp=temp.next;
//		}
//		if(temp.next.next!=null) {
//			temp.next=temp.next.next;
//			temp.next.prev=temp;
//		}
//	}
//}
//public class DobLinkedList extends Method {
//	public static void main(String[]args) {
//		insertAtBeg(1);
//		insertAtBeg(2);
//		insertAtBeg(3);
//		insertAtBeg(4);
//		insertAtEnd(1);
//		insertAtEnd(2);
//		insertAtEnd(3);
//		insertAtEnd(4);
//		insertAtPos(0,3);
//		insertAtPos(0,5);
//		insertAtPos(0,7);
//		insertAtPos(0,9);
//		delAtPos(3);
//		display();
//		display();
//			}
//
//}
//
//
//
