//package linear;
//
//class Node {
//	int data;
//	Node next;
//
//	public Node(int data) {
//		this.data = data;
//		next = null;
//	}
//}
//
//class Method {
//	static Node head = null;
//
//	public static void insertAtBeg(int data) {
//		Node newNode = new Node(data);
//		System.out.println(newNode.data);
//	}
//}
//
//public class SinglyLinkedList extends Method {
//	public static void main(String[] args) {
//		insertAtBeg(13713);
//	}
//
//}
//package linear;
//class Node {
//	int data;
//	Node next;
//	public Node(int data) {
//		this.data = data;
//		this.next = null;
//	}
//}
//class Method {
//	static Node head = null;
//	public static void insertAtBeg(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			return;
//		}
//		newnode.next = head;
//		head = newnode;
//	}
//	public static void insertAtEnd(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			return;
//		}
//		Node temp = head;
//		while (temp.next != null) {
//			temp = temp.next;
//		}
//		temp.next = newnode;
//	}
//	public static void atPos(int data, int pos) {
//		if (head == null & pos > 1) {
//			System.out.println("Invalid Position");
//			return;
//		}
//		if(pos==1) {
//			insertAtBeg(data);
//			return;
//		}
//		Node newnode = new Node(data);
//		Node temp = head;
//		int count = 2;
//		while (temp.next != null & count != pos) {
//			count++;
//			temp = temp.next;
//		}
//		newnode.next = temp.next;
//		temp.next = newnode;
//	}
//	public static void display() {
//		if (head == null) {
//			System.out.println("The Linkes list is Empty");
//		}
//		Node temp = head;
//		while (temp != null) {
//			System.out.print(temp.data + "  ");
//			temp = temp.next;
//		}
//	}
//}
//public class SinglyLinkedList extends Method {
//	public static void main(String[] args) {
//		insertAtBeg(4);
//		insertAtBeg(3);
//		insertAtBeg(2);
//		insertAtBeg(1);
//		insertAtEnd(5);
//		insertAtEnd(6);
//		insertAtEnd(7);
//		insertAtEnd(8);
//		atPos(0, 1);
//		atPos(10000, 10);
//		atPos(1000, 8);
//		atPos(100, 6);
//		display();
//	}
//}






































//
//package linear;
//class Node {
//	int data;
//	Node next;
//	public Node(int data) {
//		this.data = data;
//		this.next = null;
//	}
//}
//class Method {
//	static Node head = null;
//	public static void insertAtBeg(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			return;
//		}
//		newnode.next = head;
//		head = newnode;
//	}
//	public static void insertAtEnd(int data) {
//		Node newnode = new Node(data);
//		if (head == null) {
//			head = newnode;
//			return;
//		}
//		Node temp = head;
//		while (temp.next != null) {
//			temp = temp.next;
//		}
//		temp.next = newnode;
//	}
//	public static void atPos(int data, int pos) {
//		if (head == null & pos > 1) {
//			System.out.println("Invalid Position");
//			return;
//		}
//		if(pos==1) {
//			insertAtBeg(data);
//			return;
//		}
//		Node newnode = new Node(data);
//		Node temp = head;
//		int count = 2;
//		while (temp.next != null & count != pos) {
//			count++;
//			temp = temp.next;
//		}
//		newnode.next = temp.next;
//		temp.next = newnode;
//	}
//	public static void display() {
//		if (head == null) {
//			System.out.println("The Linkes list is Empty");
//		}
//		Node temp = head;
//		while (temp != null) {
//			System.out.println(temp.data + "  ");
//			temp = temp.next;
//		}
//	}
//}
//public class SinglyLinkedList extends Method {
//	public static void main(String[] args) {
//		insertAtBeg(4);
//		
//		insertAtEnd(5);
//		
//		insertAtEnd(7);
//		insertAtEnd(8);
//		atPos(0, 10);
//		atPos(100, 2);
//		insertAtEnd(6);
//		display();
//	}
//}















package linear;
class Node {
	int data;
	Node next;
public Node(int data) {
		this.data = data;
		this.next = null;
	}
}
class Method {
	static Node head = null;
	public static void insertAtBeg(int data) {
		Node newnode = new Node(data);
		if (head == null) {
			head = newnode;
			display();
			return;
		}
		newnode.next = head;
		head = newnode;
		display();
	}
	public static void insertAtEnd(int data) {
		Node newnode = new Node(data);
		if (head == null) {
			head = newnode;
			return;
		}
		Node temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}
		temp.next = newnode;
		display();
	}
	public static void atPos(int data, int pos) {
		if (head == null & pos > 1) {
			System.out.println("Invalid Position");
			return;
		}
		if(pos==1) {
			display();
			insertAtBeg(data);
			display();
			return;
		}
		Node newnode = new Node(data);
		Node temp = head;
		int count = 1;
		while (temp.next != null & count!= pos) {
			count++;
			temp = temp.next;
		}
		if(pos==count & temp.next==null) {
			display();
			System.out.println(temp.data);
			temp.next=newnode;
			display();
			return;
		}
		if(pos!=count) {
			display();
			System.out.println(data+" "+ pos+" "+count+" Invalid Position");
			return;
		}
		newnode.next = temp.next;
		temp.next = newnode;
		display();
	}
	public static void delAtBeg() {
		Node temp=head;
		head=head.next;
		temp.next=null;
	}
	public static void delAtEnd() {
		Node temp=head;
		while(temp.next.next!=null) {
			temp=temp.next;
		}
		temp.next=null;
	}
	public static void delAtPos(int pos) {
		Node temp=head;
		int count=1;
		while (count!= pos) {
			count++;
			temp = temp.next;
		}
		temp.next=temp.next.next;
	}
	public static void display() {
		if (head == null) {
			System.out.println("The Linkes list is Empty");
		}
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");

			temp = temp.next;
		}
		System.out.print("null"+"\n");
	}
}
public class SinglyLinkedList extends Method {
	public static void main(String[] args) {
		insertAtBeg(4);
		insertAtBeg(3);
		insertAtEnd(5);
		insertAtEnd(8);
		atPos(0, 1);
		atPos(10000, 6);
		atPos(1000,5);
		atPos(100, 5);
		delAtBeg();
		delAtEnd();
		delAtPos(5);
		delAtPos(5);
		display();
	}

}



