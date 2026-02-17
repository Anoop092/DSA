package com.avv.dsa.linked_list;
class Node{
	 private int val;
	 public Node next;
	 
	 public Node(int val) {
		 this.val = val;
		 this.next = null;
	 }
	 public int getVal() {
		 return this.val;
	 }
	
}
public class LinkedList {
  private Node head;
  private Node tail;
  private int size;
  
  public LinkedList() {
	  head = null;
	  tail = null;
	  size = 0;
  }
  public void append(int val) {
	  Node node = new Node(val);
	  if(head == null) {
		  head = node;
		  tail = node;
		  size++;
	  }else {
		  tail.next = node;
		  tail = node;
		  size++;
	  }
  }
  public void appendFirst(int val) {
	  Node node = new Node(val);
	  if(head == null) {
		  head = node;
		  tail = node;
		  size++;
	  }else {
		  node.next = head;
		  head = node;
		  size++;
		  }
  }
  public Node pop() {
	  // returns removed node from linked list;
	  if(head == null) return null;
	  Node temp = head;
	  Node prev = null;
	  while(temp.next != null) {
		  prev = temp;
		  temp = temp.next;
		}
	  tail = prev;
	  tail.next = null;
	  return temp;
  }
  public Node pop(int val) {
	  // deletes the first occurrence node
	  if (head == null) return null;
	  Node temp = head, prev = null;
      if(head.getVal() == val) {
    	  head = head.next;
    	  temp.next = null;
    	  size--;
    	  return temp;
      }
	  while(temp != null) {
		  if(temp.getVal() == val && prev != null) {
			  prev.next = temp.next;
			  temp.next = null;
			  size--;
			  break;
		  }
		  prev = temp;
		  temp = temp.next;
	  }
	  return temp == null ? null: temp;
	  
  }
  
  @Override
  public String toString(){
	  String str = "";
	   Node temp = this.head;
	   while(temp != null) {
		  str += temp.getVal()+"--->";
		  temp = temp.next;
	   }
	   str+="null";
	  return str;
	  
  }
}
