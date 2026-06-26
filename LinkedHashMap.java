package soham;

import java.util.HashMap;

public class LinkedHashMap {
	public static void main(String[] args) {
		LinkedHashmap<Integer, String> names = new LinkedHashmap <Integer, String>();
	
		
		names.put(101,"Aditya");
		names.put(120, "Soham");
		names.put(103, "Avani");
		names.put(104, "Aiswarya");
		names.put(105, "Gunjan");
		
		System.out.println(names);
		
	}

}
