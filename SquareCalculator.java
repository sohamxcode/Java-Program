package soham;

public class SquareCalculator {
	int square(int n) {
		return n * n;
	}
	public static void main(String[] args) {
		SquareCalculator sc = new SquareCalculator();
		
		int result = sc.square(10);
		
		System.out.println("Square of 5 is" + result);
		
	}

}
