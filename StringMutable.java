package soham;

public class StringMutable {
	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("Java");
		sb.append("Programming");
		System.out.println(sb);
		
		//Thread Safe
		StringBuffer sb2 = new StringBuffer("Java");
		sb2.append("Progarmming");
		System.out.println(sb2);
	}
}
