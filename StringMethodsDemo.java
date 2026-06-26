package soham;

public class StringMethodsDemo { 
	public static void main(String[] args) {
		String text = "Hello Java World";
		
		System.out.println("Original String:"+ text);
		System.out.println("Length:" + text.length());
		System.out.println("Uppercase:" + text.toUpperCase());
		System.out.println("Lowercase:"+ text.toLowerCase());
		System.out.println("Character at index 4:"+ text.charAt(4));
		System.out.println("Contains 'Java':" + text.contains("Java"));
		System.out.println("Start with 'Hello':" + text.contains("Java"));
		System.out.println("Ends with 'World':" +text.startsWith("Hello"));
		System.out.println("Index of 'Java':" +text.endsWith("World"));
		System.out.println("Last Index of 'o':" +text.lastIndexOf("Java"));
	
		
	}

}
