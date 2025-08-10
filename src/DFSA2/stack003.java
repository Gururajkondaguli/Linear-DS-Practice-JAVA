/*
 * package DFSA2;
 * 
 * import java.util.Scanner;
 * 
 * 
 * 
 * class Node { int data; Node next; Node prev; Node(int data) { this.data=data;
 * this.next=null; this.prev=prev; }
 * 
 * } public class stack003 {
 * 
 * public static void main(String[] args) { // TODO Auto-generated method stub
 * Scanner scan=new Scanner(System.in); int size=scan.nextInt();
 * 
 * 
 * int value=scan.nextInt(); Node head =new Node(value); Node current=head;
 * 
 * for(int i=2;i<=size;i++) { value=scan.nextInt(); Node newValue =new
 * Node(value); current.next=newValue; newValue.next=current; current=newValue;
 * }
 * 
 * Node temp=head; while(temp!=null) { System.out.print(temp.data + " <-> ");
 * temp=temp.next;
 * 
 * }
 * 
 * temp=head; while(temp!=null && temp.next!=null) { System.out.print(temp.data
 * + " <-> "); temp=temp.next;
 * 
 * }
 * 
 * 
 * while(temp!=null) { System.out.print(temp.data + " <-> "); temp=temp.prev;
 * 
 * }
 * 
 * }
 * 
 * }
 */
