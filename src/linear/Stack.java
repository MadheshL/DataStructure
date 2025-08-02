package linear;

class SNode{
	int data;
	SNode next;
public SNode (int data) {
	this.data = data;
	}
}
public class Stack{
	static SNode top;
	static int count = -1;
	public static void pop()
	{
	if(count == -1) {
			System.out.println("Stack is empty");
			return;
	}
}
	public static void push(int data) {
		SNode node = new SNode(data);
		if(top==null) {
			top=node;
			return;
		}

		}
	
	public static void main(String[] args) {

	}
}
