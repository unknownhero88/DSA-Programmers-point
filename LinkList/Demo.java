import java.util.*;

public class Demo extends Node {
	public static void CirculerLinkList() {
		CirculerLinkList cl = new CirculerLinkList();
		cl.addFromStart(1);
		cl.addFromEnd(2);
		cl.addFromStart(3);
		cl.addFromEnd(4);
		cl.addFromStart(5);
		cl.addFromEnd(6);
		cl.addFromStart(7);
		cl.addFromEnd(8);
		cl.addFromStart(9);
		cl.addFromEnd(10);
		cl.addFromStart(11);
		cl.addFromEnd(12);
		cl.addAtPosition(13, 11);

		cl.deleteFromEnd();
		cl.deleteFromStart();

		cl.deleteFromEnd();
		cl.deleteFromStart();

		cl.print();

		cl.deleteAtPosition(3);

		cl.print();

		System.out.println();
		System.out.println("Size of List >> " + cl.size());
	}

	public static void DoublyLinkList() {
		var dl = new DoublyLinkList();
		dl.addFromStart(10);
		dl.addFromStart(20);

		dl.print();

		dl.addAtPosition(5, 0);
		dl.addAtPosition(25, 3);

		dl.print();

		dl.addFromEnd(30);
		dl.addFromEnd(40);

		dl.print();		

		
		dl.deleteAtposition(3);
		dl.deleteAtposition(0);

		dl.print();
	}

	public static void LinearLinkList() {
		LinearLinkList ls = new LinearLinkList();

		ls.addEnd(10);
		ls.addEnd(20);
		ls.addEnd(30);
		ls.addEnd(40);
		ls.addEnd(50);

		ls.addAtPosition(35, 3);
			ls.printList();

		ls.deleteAtPosition(3);

		ls.printList();

	}

	public static void CirculerDoublyLinkList() {
	
		CirculerDoublyLinkList cl = new CirculerDoublyLinkList();

		
		cl.addAtPosition(5,0);
		
		cl.print();

		cl.addFromStart(10);
		cl.addFromStart(20);
		cl.addFromStart(30);
		
		cl.print();

		cl.addFromEnd(40);
		cl.addFromEnd(50);
		cl.addFromEnd(60);

		cl.print();

		cl.addAtPosition(45,3);

		cl.print();

		//deleting 
		cl.deleteAtPosition(3);
		cl.print();
		cl.deleteFromStart();
		cl.print();
		cl.deleteFromEnd();
		cl.print();
	}

	public static void main(String[] gg) {

		//Demo.CirculerLinkList();

		//Demo.LinearLinkList();
		
		//Demo.DoublyLinkList();

		Demo.CirculerDoublyLinkList();

	}
}