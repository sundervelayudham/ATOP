package javaCrashCourse;

import java.util.Scanner;

public class BankAccount {

		
		long account_number=1234567890;
		String Account_Holder_Name="sunder";
		static int Account_Balance=10000;
		
		public void getBalance(){
			System.out.println(Account_Balance);
		}
		
		public void getMoney(int debit) {
			
			Account_Balance= Account_Balance-debit;
			System.out.println("Amount withdrawn Successfully "+
					"Available balance is :"+Account_Balance);
			
		}
		public void addMoney(int credit) {
			
			Account_Balance= Account_Balance+credit;
			System.out.println("Amount Credited Successfully "+
					"Available balance is :"+Account_Balance);
			
		}
		
		public static void main(String [] args) {
			
			BankAccount acc = new BankAccount();
			Scanner sc = new Scanner(System.in);
			
			boolean running =true;
			
			while(running)
			{
			
			System.out.println("Please Enter the option number:1.Check balance,2.withdrawn,3.add money");
			int opt = sc.nextInt();
			
			if(opt==1) {
				acc.getBalance();
			}
			else if(opt==2) {
				System.out.println("Enter the Amount to withdrawn:");
				int debit =sc.nextInt();
				if(debit <= Account_Balance) {
				acc.getMoney(debit);
				}
				else {
					System.out.println("Insufficient Fund");
				}
			}
			else if(opt==3) {
				System.out.println("Enter the Amount to added:");
				int credit =sc.nextInt();
				acc.addMoney(credit);
				
			}
			else {
				System.out.println("Incorrect Input");
				running=false;
			}
			
			
			}
			sc.close();
			

	}

}
