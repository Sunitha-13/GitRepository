package com.collection;
import java.util.LinkedList;

public class Linkedlist {
	public static void main(String[]args) {
		LinkedList l1=new LinkedList();
		l1.add("sunitha");
		l1.add(13);
		l1.add(null);
		l1.add("sunitha");
		l1.set(0, "software");
		System.out.println(l1);
		l1.add(0,"Hanu");
		l1.addFirst("kkk");
		l1.addLast("Sai");
		System.out.println(l1);
		l1.removeFirst();
		l1.removeLast();
		System.out.println(l1);
		
	}

}