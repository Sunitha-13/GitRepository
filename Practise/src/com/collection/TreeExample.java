package com.collection;

import java.util.Comparator;
import java.util.TreeSet;

class TreeExample {
	public static void main(String[]args) {
		TreeSet t1=new TreeSet(new MyComparator());//Now we will get our customized sorting descending order
		//TreeSet t1=new TreeSet();//Now By default ascending order sorting will 
		t1.add(10);
		t1.add(0);
		t1.add(15);
		t1.add(20);
		t1.add(20);
		System.out.println(t1);
	}
}
/*class MyComparator implements Comparator {
	public int compare (Object obj1,Object obj2) {
		Integer I1=(Integer)obj1;
		Integer I2=(Integer)obj2;
		if(I1<I2)
		return +1;
		else if(I1>I2)
		return -1;
		else
		return 0;
		}
}*/
class MyComparator implements Comparator {
	public int compare(Object obj1,Object obj2) {
		Integer I1=(Integer)obj1;
		Integer I2=(Integer)obj2;
		//return I1.compareTo(I2);
		return -I1.compareTo(I2);
		}
}
