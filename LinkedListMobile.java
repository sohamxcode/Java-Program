package soham;

import java.util.LinkedList;

public class LinkedListMobile {
	public static void main(String[] args) {
		LinkedList<String>brands = new LinkedList<>();
		
	brands.add("Apple");
	brands.add("OnePlus");
	brands.add("Samsung");
	brands.add("Realme");
	
	System.out.println("First Brand:" + brands.getFirst());
	System.out.println("Last  Brand:" + brands.getLast());
	
	}

}
