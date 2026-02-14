package com.collection;

import java.util.ArrayList;

public class Arraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
              ArrayList Al=new ArrayList();
              Al.add(13);
              Al.add("Sunitha");
              Al.add("Sai");
              Al.add(16);
              Al.add('B');
              Al.add(null);
              System.out.println("values in the arryalist"+Al);
              Al.remove(4);
              System.out.println(Al);
              Al.contains("Sunitha");
              System.out.println(Al);
              Al.add(4, 'k');
              System.out.println(Al);
            
            		  
	}

}
