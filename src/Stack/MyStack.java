package Stack;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Objects;
//Stack<Integer>


public class MyStack<T> implements Comparable<T>{
   
   Object[] stack = new Object[10] ;
   
   int currentSize;
   int capacity;
   
   MyStack(){
	   capacity = 10;
	   currentSize = 0;
	   
   }
   
   
   MyStack(int capacity){
	   this.capacity = capacity;
	   currentSize = 0;
	   stack = new Object[capacity];
   }
      
   
// ------------------1. pushing data to the stack ------------------
   public void push(T data) {
	   if(currentSize >= capacity) {
		   resize();
	   }
	   stack[currentSize++] = data;
   }
 
 // -----------------2. resizing -----------------------
   public void resize() {
	    capacity += capacity / 2;
	    stack = Arrays.copyOf(stack, capacity);
	}



// ------------------3. pop data from the stack ------------------
   @SuppressWarnings("unchecked")
   public T pop() throws Exception {
	   if (isEmpty()) {
		   throw new EmptyStackException();
	   }
//	   System.out.println(this.toString());
	   T popVal = (T) stack[currentSize - 1];
	   stack[currentSize - 1] = null;
	   currentSize--;
	   
	   
	   return popVal;
	   
   }
  
   
// ------------------4. check stack is empty or not ------------------
   public boolean isEmpty() {
	   return currentSize == 0;
   }
 
   
   @SuppressWarnings("unchecked")
   public T get(int index) {
	   if(index > currentSize) {
		   throw new IndexOutOfBoundsException();
	   }
	   return (T) stack[index];
   }
   
   
 //--------------------- sorting ------------  
  @SuppressWarnings("unchecked")
public String sort() {
	  
	  for(int i = 0;i< currentSize - 1;i++) {
		  int minIndex = i;
		  
		  for(int j = i+1;j<currentSize;j++) {
			  if(((Comparable<T>) stack[minIndex]).compareTo((T) stack[j]) > 0) {
				  	minIndex = j;
			  }
		  }
		  
		  Object temp = stack[i];
		  stack[i] = stack[minIndex];
		  stack[minIndex] = temp;
	  }
	  
	  return this.toString();
  }
   
   
   
// ------------------5. get top data from the stack ------------------
   @SuppressWarnings("unchecked")
public T peek() throws Exception {
	   
	   if (isEmpty()) {
		   throw new EmptyStackException();
	   }
	   
	   return (T) stack[currentSize -1];
   }
   
// ------------------6. get bottom data from the stack ------------------
   @SuppressWarnings("unchecked")
public T firstElement() throws Exception {
	   if (isEmpty()) {
		   throw new EmptyStackException();
	   }
	  
	   return (T) stack[0];
   }

   
//-----------------7. clear all data from the stack -----------------
   public void clear() throws Exception{
	   if(isEmpty()) {
		   throw new EmptyStackException();
	   }
	   else{
		   for(int i=0;i<currentSize;i++) {
			   stack[i] = null;
		   }
		   currentSize =0;
	   }
   }
   
   
   //---------------8. toString() ----------------------
   @Override
   public String toString() {
       if (isEmpty()) return "Stack is Empty";

       StringBuilder sb = new StringBuilder("[");
       for (int i = 0; i < currentSize; i++) {
           sb.append(stack[i]);
           if (i < currentSize - 1) sb.append(", ");
       }
       sb.append("]");
       return sb.toString();
   }
   
   
   // -----------------9. capacity -------------------
   public int capacity() {
	   return capacity;
   }
   
   
// -----------------10. Size -------------------
   public int size() {
	   return currentSize;
   }
   
   
 // ----------------11. Contains ---------------
   public boolean contains(T ele) {
	   
	   for(int i=0;i< currentSize;i++) {
		   if(stack[i].equals(ele)) {
			   return true;
		   }
	   }
	   return false;   
   }
   
   
   // ---------------- 12. reverse --------------------
   public String reverse() {
	   Object[] tempArr = new Object[currentSize];
	   int index=0;
	   for(int i=currentSize -1 ;i>=0;i--) {
		   tempArr[index++] = stack[i];
	   }
	   stack = tempArr;
//	   System.out.println(this.toString());
	   
	   return this.toString();
   }
   

// ----------------------13. search ---------------------
   public int search(T ele) {
	    if (isEmpty()) {
	        throw new EmptyStackException();
	    }

	    System.out.println(stack[0]);
	    int currentPos = 0;
	    for (int i = currentSize - 1; i >= 0; i--) {
	        if (stack[i] != null && stack[i].equals(ele)) {
	        	
	            return currentPos; 
	        }
	        currentPos++;
	    }

	    return -1; //if the value is not found
	}

   
   
   // -------------------14. add -------------------
   public void add(int index , T element ) {
	   if(index < 0 || index > currentSize) {
		   throw new IndexOutOfBoundsException();
	   }
	   if(currentSize == capacity || index >= currentSize) {
		   resize();
	   }
	   for(int i = currentSize ; i>index;i--) {
		   stack[i] = stack[i-1];
	   }
	   stack[index] = element;
	   currentSize++;
//	   System.out.println(this.toString());
   }
   
   
   
   
   // ------------------15. remove ------------------
   public void remove(int index) {
	   
	   if (index < 0 || index > currentSize) {
		   throw new IndexOutOfBoundsException();
	   }
	   for(int i = index;i < currentSize -1;i++) {
		   stack[i] = stack[i+1];
	   }
	   stack[currentSize -1] = null;
	   currentSize--;
//	   System.out.println(this.toString());
   }
   
   //------------------- 16.indexOf -------------------
   public int indexOf(Object o) {
	   for(int i=0;i<currentSize;i++) {
		   if(stack[i].equals(o)) return i;
	   }
	   
	   return -1;
   }
   
 //------------------- 17. indexOf -------------------
   public int indexOf(Object o , int index) {

	   for(int i=index;i<currentSize;i++) {
		   if(stack[i].equals(o)) return i;
	   }
	   
	   return -1;
   }

   
 //-------------------18. lastIndexOf -------------------
   public int lastIndexOf(Object o) {
	   for(int i=currentSize -1;i >= 0;i--) {
		   if(stack[i].equals(o)) return i;
	   }
	   
	   return -1;
   }
   
 //-------------------19. lastIndexOf -------------------
   public int lastIndexOf(Object o , int index) {

	   for(int i=index - 1;i >= 0;i--) {
		   if(stack[i].equals(o)) return i;
	   }
	   
	   return -1;
   }


   @Override
   public int compareTo(T o) {
	// TODO Auto-generated method stub
	return 0;
   }
   
}