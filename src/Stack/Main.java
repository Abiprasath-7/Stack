package Stack;

public class Main {
	public static void main(String[] args) throws Exception {
		MyStack<Integer> ms = new MyStack<>();
//		System.out.println(ms.contains(7));
		ms.push(1);	
		ms.push(2);
		ms.push(3);
		ms.push(78);
		ms.push(13);
		ms.push(24);
		ms.push(13);
		
		System.out.println("Stack before adding Element\n" + ms.toString());
		ms.add(4,6);
		System.out.println("Stack After adding Element\n"+ms.toString());
		
		ms.remove(5);
		System.out.println("Stack Afer removing index 5\n" + ms.toString());
//		System.out.println(ms.contains(4));
		System.out.println("Contains: "+ms.contains(7));
		System.out.println("Get: "+ ms.get(2));
		System.out.println("Capacity: "+ms.capacity());
		System.out.println("Size of the stack: "+ms.size());
		System.out.println("Index of 10 is "+ ms.indexOf(10));
		System.out.println("Index of 13 is "+ ms.indexOf(13));
		System.out.println("Index of 13 is "+ ms.indexOf(13,5));
		System.out.println("Index of 13 is "+ ms.indexOf(13,3));
		System.out.println("Last Index of 10 is "+ ms.lastIndexOf(10));
		System.out.println("Last Index of 13 is "+ ms.lastIndexOf(13));
		System.out.println("Last Index of 3 is "+ ms.lastIndexOf(3,5));
		System.out.println("Last Index of 13 is "+ ms.lastIndexOf(13,3));
//		ms.clear();
		System.out.println("Pop element: "+ms.pop());
		System.out.println(ms.toString());
		System.out.println("Reverse of the stack: "+ms.reverse());
//		ms.sort(ms);
		System.out.println("Peek of the stack: "+ms.peek());
		System.out.println("First element of the stack: "+ms.firstElement());
		
//		ms.add(2, 2);
		System.out.println("Search: "+ms.search(78));
		
		System.out.println( "Stack is Empty: " + ms.isEmpty());
		
		System.out.println("Sorted stack: "+ms.sort());
		
		// clear
		ms.clear();
		System.out.println("Stack is Empty: "+ms.isEmpty());
		
		
	}
	
}
