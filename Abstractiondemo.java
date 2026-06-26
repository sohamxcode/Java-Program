package soham;

abstract class ATM{
	abstract void withdraw();
}

class HDFC extends ATM{
	void withdraw() {
		System.out.println("Money withdraw successfully");
	}
}

public class Abstractiondemo {
	public static void main(String[] args) {
		ATM m = new HDFC();
		m.withdraw();
	}

}

