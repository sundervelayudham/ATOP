package javaCrashCourse;

public class staticclass{
	
//	public static void method1() {
//		System.out.println("Static method");
//	}
//	public void method2() {
//		System.out.println("Non-static");
//	}
//	static {
//		System.out.println("static blocks1");
//	}
//	static {
//		System.out.println("static blocks2");
//	}
//	
    int account_bal=0;
	String depositedBy;
	
	
	public static void main(String[] args) {

		staticclass c = new staticclass();
		c.account_bal=1000;
		c.depositedBy="Sunder";
		staticclass c1 = new staticclass();
		c1.account_bal=2000;
		c1.depositedBy="Sharu";
		
		System.out.println("1st account balance "+c.account_bal);
		System.out.println("1st depositedBy "+c.depositedBy);
		System.out.println("2st account balance "+c1.account_bal);
		System.out.println("2st account balance "+c1.depositedBy);
		
		
	}

}
