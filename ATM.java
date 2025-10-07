package Java;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Chandru {
	static void printReceipt(String term,String card,String txn,String transaction,String name,String accNo,float amount,float balance) {
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String Date = currentDate.format(dateFormatter);
		
		LocalTime currentTime = LocalTime.now();
		DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
		String Time = currentTime.format(timeFormatter);
		
		System.out.println("\n\nVisit us at www.statebankofindia.com \n");
		
		
		System.out.println("\tएटीएम ग्राहक सलाह/ATM Customer Advice \n");
		
		System.out.println("SATTUR CASHPOINT \n");
		
        System.out.println("\t\tSTATE BANK OF INDIA \n");
        System.out.println("===============================================");
        System.out.println("Date: " + Date +"\t\tTime: " + Time+"\n");
        System.out.println("TERM             : " + term);
        System.out.println("CARD NUMBER      : " + card);
        System.out.println("TXN.  NO         : " + txn);
        System.out.println("Account Holder   : " + name);
        System.out.println("Account Number   : " + accNo);
        System.out.println("Transaction Type : " + transaction);
        if (amount > 0) {
            System.out.println("Transaction Amt  : " + amount);
        }
        System.out.println("Available Balance: " + balance);
              
        System.out.println("\n\n\nVisit us at www.statebankofindia.com");
        
	}
	
	static void Printreceipt(String term,String card,String txn,String transaction,String name,String accNo,float balance) {
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String Date = currentDate.format(dateFormatter);
		
		LocalTime currentTime = LocalTime.now();
		DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
		String Time = currentTime.format(timeFormatter);
		
	    System.out.println("\n\nVisit us at www.statebankofindia.com \n");
		
		
		System.out.println("\tएटीएम ग्राहक सलाह/ATM Customer Advice \n");
		
		System.out.println("SATTUR CASHPOINT \n");
		
        System.out.println("\t\tSTATE BANK OF INDIA \n");
        System.out.println("===============================================");
        System.out.println("Date: " + Date +"\t\tTime: " + Time+"\n");
        System.out.println("TERM             : " + term);
        System.out.println("CARD NUMBER      : " + card);
        System.out.println("TXN.  NO         : " + txn);
        System.out.println("Account Holder   : " + name);
        System.out.println("Account Number   : " + accNo);
        System.out.println("Transaction Type : " + transaction);
        System.out.println("Available Balance: " + balance);
        System.out.println("\n\n\nVisit us at www.statebankofindia.com");
	}
	 
	
	 static void AtmPin(int PIN , boolean pin) {
		 Scanner p = new Scanner(System.in);
		 for (int i = 1; i <= 3; i++) {
	            System.out.println("Enter Your ATM PIN Number:\n");
	   		 int correct_pin = p.nextInt();
	  	
	   		 if (PIN == correct_pin) {
	   			 pin = true;
	   			 break;
	   		 }else
	   			 System.out.println("Enter 4-digit Valid PIN Number,Warning:(" + i + "/3)  Wrong PIN !\n");
	   			    
	   	 }
		 
		 if(!pin) {
			 System.out.println("Account Locked.");
	         System.exit(0);
		}
	}
	 
	   
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner c = new Scanner(System.in);
		float balance = 10000;
		int PIN = 2424;
		String term = "S5NW000961626";
		String card = "1245 5172 6742";
		String txn = "9944";
		String Name = "Chandrukumar";
		String accNo = "0321456978";

		       		 
		while (true) {
			System.out.println("\n");
			System.out.println("\t \t  State Bank Of India \n");
		    System.out.println("1.Deposit");
		    System.out.println("2.Withdrawal");
		    System.out.println("3.Balance Enquiry");
		    System.out.println("4.Pin Change");
		    System.out.println("5.Exit \n");
		    
		
		    System.out.println("Enter Your Choice:");
		    int bank = c.nextInt();
		    
	 	
		
		switch(bank)
		   {
		    case 1 :
		    	 
		    	 System.out.println("Enter Your Deposit Amount:");
			     int dep = c.nextInt();
			     if (dep > 0) {
			    	 AtmPin(PIN,false);
			    	  balance += dep;
                      printReceipt(term,card,txn,"Deposit",Name,accNo,dep,balance);}
			     else
			    	 System.out.println("Error! Enter Valid Amount");
			     break;
			     
            case 2 :
            	 System.out.println("Enter Your Withdrawal Amount:");
                 int wit = c.nextInt();
                 if (( balance- wit >= 5000)&&(wit != 0 )){
                	 AtmPin(PIN,false);
                     balance -= wit;
                     printReceipt(term,card,txn,"Withdrawal",Name,accNo,wit,balance);
                 } else if (wit <= 0) {
                	 AtmPin(PIN,false);
                     System.out.println("Error! Enter Valid Amount");
                 }
                 break;
            case 3 :
			    if (5000 < balance) { 
			    	 AtmPin(PIN,false);
			    	 Printreceipt(term,card,txn,"Balance Enquiry",Name,accNo,balance);
			    } else if (balance == 5000 ) {
			    	System.out.println(" Warning: You have maintained only Minimum balance.");}
			    else {
			    	System.out.println(" Warning: Minimum balance of ₹5000 not maintained.");}
			   break;
            case 4 :
            	  System.out.println("Enter Your Old PIN Number:");
            	  int oldpin = c.nextInt();
            	  if (oldpin == PIN) {
            		  System.out.println("Enter Your New PIN Number:");
            	      int newpin = c.nextInt();
            	      System.out.println("Confirm Your New PIN Number:");
            	      int confirmpin = c.nextInt();
            	      if (newpin == confirmpin) {
            	    	  PIN = newpin;
            	    	  System.out.println("\n PIN Changed Successfully.\n");
            	          System.out.println("Enter Your New ATM 'PIN Number':\n");
            	          int currentpin = c.nextInt();
            	          if (PIN == currentpin) { 
            	        	  System.out.println("New PIN Verified Successfully.\n") ;
            	        	 
            	         }else
            	            	System.out.println("New PIN Not Verified.try again.");
            	     }else 
            	          System.out.println("Error! 'Wrong PIN'. \n");   
            	     
            	  }else 
            	    	System.out.println("Try again, PIN Number Mismatched.\n");
            	        break;
			   
            case 5 :
			    System.out.println("\t \t Thank You for banking with SBI");
			    c.close();
			    return;
//			    System.exit(0);
			      
			default:
				System.out.println("Invalid Choice, Please try again.\n");
		   }
	    	
		
		}
				
			
	}
 

}
