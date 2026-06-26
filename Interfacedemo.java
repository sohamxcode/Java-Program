package soham;

interface ATM1{
	public void withdraw();
	
}

class axis implements ATM1{
	public void withdraw() {
		System.out.println("Money withdraw successfully");
	}
}

public class Interfacedemo {
	public static void main(String[] args) {
		axis a = new axis();
		a.withdraw();
	}

}
