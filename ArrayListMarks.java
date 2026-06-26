package soham;

import java.util.ArrayList;

public class ArrayListMarks {
	public static void main(String[] args) {
		ArrayList<Integer>marks = new ArrayList<Integer>();
	
	    
		marks.add(70);
		marks.add(75);
		marks.add(80);
		marks.add(85);
		marks.add(90);
		
		marks.set(2,95);
		
		System.out.println("Final Marks:" + marks);
		
	}
}

