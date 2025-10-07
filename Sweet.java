package Java;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SweetShop {
	 static int bill = 1;
	 
	 static void ChoEc(String swe,float pri, int quan, float amt,float bal,float dis,float total,float gst) {
		
		LocalDate  cd = LocalDate.now();
		DateTimeFormatter df = DateTimeFormatter.ofPattern("dd-MM-yy");
		String date = cd.format(df);
		
		LocalTime ct = LocalTime.now();
		DateTimeFormatter tf = DateTimeFormatter.ofPattern("HH:mm:ss");
		String time = ct.format(tf);
		
		System.out.println("\n===============================================\n");
		System.out.println("\t\t C.K Sweet Corner \n");
		System.out.println("===============================================");
		System.out.println("Date:"+date+"\t\t\t"+"Time"+time);
		System.out.println("===============================================");
		System.out.println("Bill No.                :"+ bill++);
		System.out.println("Order Item              :"+ swe);
		System.out.println("Quantity                :"+ quan);
		System.out.println("Price                   :"+ pri);
		System.out.println("- 10% Discount          :"+ dis);
		System.out.println("+ 5% GST                :"+ gst);
		System.out.println("===============================================");
		System.out.println("Total Price Amount      :"+ total);
		System.out.println("Paid                    :"+ amt+"\n");
		System.out.println("Balance                 :"+ bal);
		System.out.println("===============================================");
		System.out.println("\t Thanks For Visiting Our Shop");
		System.out.println("=============================================== \n");
				
	}
	 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sweet = new Scanner(System.in);
		 int stock = 20;
		 int stock1 =50; 
		 int stock2 = 150;
		 int stock3 = 40;
		 int stock4 = 60;
		 int stock5 = 100;
		 int stock6 = 200;
		 int stock7 = 250;
		 int stock8 = 35;
		 int stock9 = 30;
	while(true) {
		System.out.println("\t  Welcome to C.K Sweet Corner \n");
		System.out.println("1.Chocolate Éclairs");
		System.out.println("2.Red Velvet Cupcakes");
		System.out.println("3.Macarons");
		System.out.println("4.Gulab Jamun");
		System.out.println("5.Baklava");
		System.out.println("6.Donuts (Glazed / Filled)");
		System.out.println("7.Brownies");
		System.out.println("8.Cheesecake");
		System.out.println("9.Rasgulla");
		System.out.println("10.Fruit Tart");
		System.out.println("0.Exit \n");
		
        System.out.println("Enter Your Choice:");
        int shop = sweet.nextInt();
        
        switch(shop)
        {
        case 1:
        	String swe = "Chocolate Éclairs";
        	float price = 450.50f;
        	System.out.println("Price:"+price);
          	System.out.println("Available Quantity:"+stock);
            System.out.println("Enter Your Quantity:");
            int q = sweet.nextInt();
            if (q <= stock && 0 != q) {
            
            	float p = q * price;
            	
            	//Ternary Conditional Operator 
            	
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
            	if (total <= amt) {
            		stock -= q;
            		
            		ChoEc(swe,p,q,amt,bal,discount,total,gst);
            		
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock);
                break;
            
        case 2:
        	String swe1 = "Red Velvet Cupcakes";
        	float price1 = 525.75f;
        	System.out.println("Price:"+price1);
        	System.out.println("Available Quantity:"+stock1);
            System.out.println("Enter Your Quantity:");
            int q1 = sweet.nextInt();
            if (q1 <= stock1 && 0 < q1) {
            	float p = q1 * price1;
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
        		if (total <= amt) {
            		stock1 -= q1;
            	
            		ChoEc(swe1,p,q1,amt,bal,discount,total,gst);
            		
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock1);
                break;
            
        case 3:
        	String swe2 = "Macarons";
        	float price2 = 75.75f;
        	System.out.println("Price:"+price2);
        	System.out.println("Available Quantity:"+stock2);
            System.out.println("Enter Your Quantity:");
            int q2 = sweet.nextInt();
            if (q2 <=stock2 && 0 < q2) {
            	float p = q2 * price2;
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
        		if (total <= amt) {
            		stock2 -= q2;
            		
            		ChoEc(swe2,p,q2,amt,bal,discount,total,gst);
            		
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock2);
                break;
            
        case 4:
        	String swe3 = "Gulab Jamun";
        	float price3 = 92.00f;
        	System.out.println("Price:"+price3);
        	System.out.println("Available Quantity:"+stock3);
            System.out.println("Enter Your Quantity:");
            int q3 = sweet.nextInt();
            if (q3 <=stock3 && 0 < q3) {
            	float p = q3 * price3;
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
        		if (total <= amt) {
            		stock3 -= q3;
            		
            		ChoEc(swe3,p,q3,amt,bal,discount,total,gst);
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock3);
                break;
            
        case 5:
        	String swe4 = "Baklava";
        	float price4 = 70.50f;
        	System.out.println("Price:"+price4);
        	System.out.println("Available Quantity:"+stock4);
            System.out.println("Enter Your Quantity:");
            int q4 = sweet.nextInt();
            if (q4 <=stock4 && 0 < q4) {
            	float p = q4 * price4;
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
            	if (total <= amt) {
            		stock4 -= q4;
            		
            		ChoEc(swe4,p,q4,amt,bal,discount,total,gst);
            		
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock4);
                break;
            
        case 6:
        	String swe5 = "Donuts (Glazed / Filled)";
        	float price5 = 210.28f;
        	System.out.println("Price:"+price5);
        	System.out.println("Available Quantity:"+stock5);
            System.out.println("Enter Your Quantity:");
            int q5 = sweet.nextInt();
            if (q5 <=stock5 && 0 < q5) {
            	float p = q5 * price5;
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
        		if (total <= amt) {
            		stock5 -= q5;
            		
            		ChoEc(swe5,p,q5,amt,bal,discount,total,gst);
            		
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock5);
                break;
            
        case 7:
        	String swe6 = "Brownies";
        	float price6 = 45.20f;
        	System.out.println("Price:"+price6);
        	System.out.println("Available Quantity:"+stock6);
            System.out.println("Enter Your Quantity:");
            int q6 = sweet.nextInt();
            if (q6 <=stock6 && 0 < q6) {
            	float p = q6 * price6;
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
        		if (total <= amt) {
            		stock6 -= q6;
            		
            		ChoEc(swe6,p,q6,amt,bal,discount,total,gst);
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock6);
                break;
            
        case 8:
        	String swe7 = "Cheesecake";
        	float price7 = 25.75f;
        	System.out.println("Price:"+price7);
        	System.out.println("Available Quantity:"+stock7);
            System.out.println("Enter Your Quantity:");
            int q7 = sweet.nextInt();
            if (q7 <=stock7 && 0 < q7) {
            	float p = q7 * price7;
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
        		if (total <= amt) {
            		stock7 -= q7;
            		
            		ChoEc(swe7,p,q7,amt,bal,discount,total,gst);
            		
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock7);
                break;
            
        case 9:
        	String swe8 = "Rasgulla";
        	float price8 = 100.10f;
        	System.out.println("Price:"+price8);
        	System.out.println("Available Quantity:"+stock8);
            System.out.println("Enter Your Quantity:");
            int q8 = sweet.nextInt();
            if (q8 <=stock8 && 0 < q8) {
            	float p = q8 * price8;
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
        		if (total <= amt) {
            		stock8 -= q8;
            		
            		ChoEc(swe8,p,q8,amt,bal,discount,total,gst);            		
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock8);
                break;
        	
        case 10:
        	String swe9 = "Fruit Tart";
        	float price9 = 50.50f;
        	System.out.println("Price:"+price9);
        	System.out.println("Available Quantity:"+stock9);
            System.out.println("Enter Your Quantity:");
            int q9 = sweet.nextInt();
            if (q9 <= stock9 && 0 < q9) {
            	float p = q9 * price9;
            	float discount = (p > 1000) ? p * 0.10f:0;            
        		float gst = (p > 500) ? p * 0.05f:0;
        		float total = (p - discount) + gst;
        		System.out.println("Total Price: ₹"+total+"\n");
            	System.out.println("Enter Your Amount:");
            	float amt = sweet.nextFloat();
        		float bal = amt - total ;
        		if (total <= amt) {
            		stock9 -= q9;
            		
            		ChoEc(swe9,p,q9,amt,bal,discount,total,gst);
            		
            	}else
            		System.out.println("Invalid Amount !");
            }else
            	System.out.println("Invalid Quantity,Available Quantity:"+stock9);
                break;
        
        case 0:
        	System.out.println("\t Thanks For Visiting Our Shop");
        	sweet.close();
        	return;
        	
        default:
        	System.out.println("Invalid Choice, Please try again.\n");
        	
        
        } 
		
		
	   }

	}

}
