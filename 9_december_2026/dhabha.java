package santosh;

import java.util.Scanner;

public class menu {

	public static void main(String[] args) {
		
		//Price 
		//starter 
		int Paneer_Tikka_price=180;
		int Veg_Spring_Roll_price=120;
		int Hara_Bhara_kebab_price=150;
		int Tomata_soup_price=90;
		
		//main_course
		int Paneer_butter_masala_price=220;
		int Veg_biryani_price=180;
		int Dal_tadka_price=140;
		int Kadai_vegatable_price=170;
		
		//breads
		int Butter_naan_price=30;
		int Tandoori_roti_price=20;
		int Garlic_naan_price=40;
		
		//beverages 
		int cold_coffee_price=70;
		int Masala_chai_price=30;
		int Fresh_lime_soda_price=50;
		int Mango_lassi_price=60;
		
		//desserts
		int Gulab_jamun_price=60;
		int Ice_cream_price=80;
		int Rasmalai_price=90;
		int Brownie_price=120;
		
		//bill 
		int bill =0;
		
		int choice = 0;
		
		// count items 
		int Panner_tikka_count=0;
		int Veg_Spring_Roll_count=0;
		int Hara_Bhara_kebab_count=0;
		int Tomata_soup_count=0;
		
		int Paneer_butter_masala_count=0;
		int Veg_biryani_count=0;
		int Dal_tadka_count=0;
		int Kadai_vegatable_count=0;
		
		int Butter_naan_count=0;
		int Tandoori_roti_count=0;
		int Garlic_naan_count=0;
		
		int cold_coffee_count=0;
		int Masala_chai_count=0;
		int Fresh_lime_soda_count=0;
		int Mango_lassi_count=0;
		
		int Gulab_jamun_count=0;
		int Ice_cream_count=0;
		int Rasmalai_count=0;
		int Brownie_count=0;
		
		
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("---------------------------------------");
			System.out.println("|           Welcome to hotel          |");
			System.out.println("---------------------------------------");
			System.out.println();
			System.out.println("Hello sir , how may i help you ! ( To access Menu - enter '0' or '6' to Quit ) ");
			 
			switch(choice)
			{
			case 0:
				System.out.println("---------------------------------");
				System.out.println("|             MENU              |");
				System.out.println("|	1.starter               |");
				System.out.println("|	2.main_course           |");
				System.out.println("|	3.breads                |");
				System.out.println("|	4.beverages             |");
				System.out.println("|	5.desserts              |");
				System.out.println("---------------------------------");
				System.out.println("|   6.Billing and Exit          |");
				System.out.println("---------------------------------");
				System.out.print("select the choice : ");
				choice = sc.nextInt();
				break ;
				
			case 1:
				System.out.println("---------------------------------");
				System.out.println("|            STARTER            |");
				System.out.println("|	101.Paneer_Tikka         |");
				System.out.println("|	102.Veg_Spring_Roll      |");
				System.out.println("|	103.Hara_Bhara_kebab     |");
				System.out.println("|	104.Tomata_soup          |");
				System.out.println("|	105.Back to Menu         |");
				System.out.println("---------------------------------");
				System.out.println("|   6.Billing and Exit          |");
				System.out.println("---------------------------------");
				System.out.print("select the choice : ");
				choice=sc.nextInt();
				switch(choice) {   //for case 1
					case 101:
						System.out.print("Enter the quantity : ");
						int Q_Paneer_Tikka=sc.nextInt();
						Panner_tikka_count+=Q_Paneer_Tikka;
						bill =bill + (Q_Paneer_Tikka*Paneer_Tikka_price);
						choice=1;
						break;
					case 102:
						System.out.print("Enter the quantity : ");
						int Q_Veg_Spring_Roll=sc.nextInt();
						Veg_Spring_Roll_count+=Q_Veg_Spring_Roll;
						bill =bill + (Q_Veg_Spring_Roll*Veg_Spring_Roll_price);
						choice=1;
						break;
					case 103:
						System.out.print("Enter the quantity : ");
						int Q_Hara_Bhara_kebab=sc.nextInt();
						Hara_Bhara_kebab_count+=Q_Hara_Bhara_kebab;
						bill =bill + (Q_Hara_Bhara_kebab*Hara_Bhara_kebab_price);
						choice=1;
						break;
					case 104:
						System.out.print("Enter the quantity : ");
						int Q_Tomata_soup=sc.nextInt();
						Tomata_soup_count+=Q_Tomata_soup;
						bill =bill + (Q_Tomata_soup*Tomata_soup_price);
						choice=1;
						break;
					case 105:
						choice = 0;
						break;
					case 6:
						break;
					default:
						System.out.println("Invalid choice !");
						choice=1;
				}
				break;
				
			case 2:
				System.out.println("---------------------------------");
				System.out.println("|          MAIN COURSE          |");
				System.out.println("|	201.Paneer_butter_masala |");
				System.out.println("|	202.Veg_biryani          |");
				System.out.println("|	203.Dal_tadka            |");
				System.out.println("|	204.Kadai_vegatable      |");
				System.out.println("|	205.Back to Menu         |");
				System.out.println("---------------------------------");
				System.out.println("|   6.Billing and Exit          |");
				System.out.println("---------------------------------");
				System.out.print("select the choice : ");
				choice=sc.nextInt();
				switch(choice) {   //for case 2
					case 201:
						System.out.print("Enter the quantity : ");
						int Q_Paneer_butter_masala=sc.nextInt();
						Paneer_butter_masala_count+=Q_Paneer_butter_masala;
						bill =bill + (Q_Paneer_butter_masala*Paneer_butter_masala_price);
						choice=2;
						break;
					case 202:
						System.out.print("Enter the quantity : ");
						int Q_Veg_biryani=sc.nextInt();
						Veg_biryani_count+=Q_Veg_biryani;
						bill =bill + (Q_Veg_biryani*Veg_biryani_price);
						choice=2;
						break;
					case 203:
						System.out.print("Enter the quantity : ");
						int Q_Dal_tadka=sc.nextInt();
						Dal_tadka_count+=Q_Dal_tadka;
						bill =bill + (Q_Dal_tadka*Dal_tadka_price);
						choice=2;
						break;
					case 204:
						System.out.print("Enter the quantity : ");
						int Q_Kadai_vegatable=sc.nextInt();
						Kadai_vegatable_count+=Q_Kadai_vegatable;
						bill =bill + (Q_Kadai_vegatable*Kadai_vegatable_price);
						choice=2;
						break;
					case 205:
						choice = 0;
						break;
					case 6:
						break;
					default:
						System.out.println("Invalid choice !");
						choice=2;
				}
				break;
				
			case 3:
				System.out.println("---------------------------------");
				System.out.println("|            BREADS             |");
				System.out.println("|	301.Butter_naan          |");
				System.out.println("|	302.Tandoori_roti        |");
				System.out.println("|	303.Garlic_naan          |");
				System.out.println("|	304.Back to Menu         |");
				System.out.println("---------------------------------");
				System.out.println("|   6.Billing and Exit          |");
				System.out.println("---------------------------------");
				System.out.print("select the choice : ");
				choice=sc.nextInt();
				switch(choice) {   //for case 3
					case 301:
						System.out.print("Enter the quantity : ");
						int Q_Butter_naan=sc.nextInt();
						Butter_naan_count+=Q_Butter_naan;
						bill =bill + (Q_Butter_naan*Butter_naan_price);
						choice=3;
						break;
					case 302:
						System.out.print("Enter the quantity : ");
						int Q_Tandoori_roti=sc.nextInt();
						Tandoori_roti_count+=Q_Tandoori_roti;
						bill =bill + (Q_Tandoori_roti*Tandoori_roti_price);
						choice=3;
						break;
					case 303:
						System.out.print("Enter the quantity : ");
						int Q_Garlic_naan=sc.nextInt();
						Garlic_naan_count+=Q_Garlic_naan;
						bill =bill + (Q_Garlic_naan*Garlic_naan_price);
						choice=3;
						break;
					case 304:
						choice = 0;
						break;
					case 6:
						break;
					default:
						System.out.println("Invalid choice !");
						choice=3;
				}
				break;
				
			case 4:
				System.out.println("---------------------------------");
				System.out.println("|           BEVERAGES           |");
				System.out.println("|	401.cold_coffee          |");
				System.out.println("|	402.Masala_chai          |");
				System.out.println("|	403.Fresh_lime_soda      |");
				System.out.println("|	404.Mango_lassi          |");
				System.out.println("|	405.Back to Menu         |");
				System.out.println("---------------------------------");
				System.out.println("|   6.Billing and Exit          |");
				System.out.println("---------------------------------");
				System.out.print("select the choice : ");
				choice=sc.nextInt();
				switch(choice) {   //for case 4
					case 401:
						System.out.print("Enter the quantity : ");
						int Q_cold_coffee=sc.nextInt();
						cold_coffee_count+=Q_cold_coffee;
						bill =bill + (Q_cold_coffee*cold_coffee_price);
						choice=4;
						break;
					case 402:
						System.out.print("Enter the quantity : ");
						int Q_Masala_chai=sc.nextInt();
						Masala_chai_count+=Q_Masala_chai;
						bill =bill + (Q_Masala_chai*Masala_chai_price);
						choice=4;
						break;
					case 403:
						System.out.print("Enter the quantity : ");
						int Q_Fresh_lime_soda=sc.nextInt();
						Fresh_lime_soda_count+=Q_Fresh_lime_soda;
						bill =bill + (Q_Fresh_lime_soda*Fresh_lime_soda_price);
						choice=4;
						break;
					case 404:
						System.out.print("Enter the quantity : ");
						int Q_Mango_lassi=sc.nextInt();
						Mango_lassi_count+=Q_Mango_lassi;
						bill =bill + (Q_Mango_lassi*Mango_lassi_price);
						choice=4;
						break;
					case 405:
						choice = 0;
						break;
					case 6:
						break;
					default:
						System.out.println("Invalid choice !");
						choice=4;
				}
				break;
				
			case 5:
				System.out.println("---------------------------------");
				System.out.println("|           DESSERTS            |");
				System.out.println("|	501.Gulab_jamun          |");
				System.out.println("|	502.Ice_cream            |");
				System.out.println("|	503.Rasmalai             |");
				System.out.println("|	504.Brownie              |");
				System.out.println("|	505.Back to Menu         |");
				System.out.println("---------------------------------");
				System.out.println("|   6.Billing and Exit          |");
				System.out.println("---------------------------------");
				System.out.print("select the choice : ");
				choice=sc.nextInt();
				switch(choice) {   //for case 5
					case 501:
						System.out.print("Enter the quantity : ");
						int Q_Gulab_jamun=sc.nextInt();
						Gulab_jamun_count+=Q_Gulab_jamun;
						bill =bill + (Q_Gulab_jamun*Gulab_jamun_price);
						choice=5;
						break;
					case 502:
						System.out.print("Enter the quantity : ");
						int Q_Ice_cream=sc.nextInt();
						Ice_cream_count+=Q_Ice_cream;
						bill =bill + (Q_Ice_cream*Ice_cream_price);
						choice=5;
						break;
					case 503:
						System.out.print("Enter the quantity : ");
						int Q_Rasmalai=sc.nextInt();
						Rasmalai_count+=Q_Rasmalai;
						bill =bill + (Q_Rasmalai*Rasmalai_price);
						choice=5;
						break;
					case 504:
						System.out.print("Enter the quantity : ");
						int Q_Brownie=sc.nextInt();
						Brownie_count+=Q_Brownie;
						bill =bill + (Q_Brownie*Brownie_price);
						choice=5;
						break;
					case 505:
						choice = 0;
						break;
					case 6:
						break;
					default:
						System.out.println("Invalid choice !");
						choice=5;
				}
				break;
				
			case 6:
				break;
				
			default:
				System.out.println("Invalid choice !");
				choice=0;
			}
					
		}while (choice != 6 );
		
		// ---------- BILL ----------
		System.out.println();
		System.out.println("=========================================");
		System.out.println("                  BILL                   ");
		System.out.println("=========================================");
		
		if(Panner_tikka_count>0) {
			System.out.println("Paneer Tikka           "+Panner_tikka_count+" x "+Paneer_Tikka_price+" = "+(Panner_tikka_count*Paneer_Tikka_price));
		}
		if(Veg_Spring_Roll_count>0) {
			System.out.println("Veg Spring Roll        "+Veg_Spring_Roll_count+" x "+Veg_Spring_Roll_price+" = "+(Veg_Spring_Roll_count*Veg_Spring_Roll_price));
		}
		if(Hara_Bhara_kebab_count>0) {
			System.out.println("Hara Bhara Kebab       "+Hara_Bhara_kebab_count+" x "+Hara_Bhara_kebab_price+" = "+(Hara_Bhara_kebab_count*Hara_Bhara_kebab_price));
		}
		if(Tomata_soup_count>0) {
			System.out.println("Tomato Soup            "+Tomata_soup_count+" x "+Tomata_soup_price+" = "+(Tomata_soup_count*Tomata_soup_price));
		}
		
		if(Paneer_butter_masala_count>0) {
			System.out.println("Paneer Butter Masala   "+Paneer_butter_masala_count+" x "+Paneer_butter_masala_price+" = "+(Paneer_butter_masala_count*Paneer_butter_masala_price));
		}
		if(Veg_biryani_count>0) {
			System.out.println("Veg Biryani            "+Veg_biryani_count+" x "+Veg_biryani_price+" = "+(Veg_biryani_count*Veg_biryani_price));
		}
		if(Dal_tadka_count>0) {
			System.out.println("Dal Tadka              "+Dal_tadka_count+" x "+Dal_tadka_price+" = "+(Dal_tadka_count*Dal_tadka_price));
		}
		if(Kadai_vegatable_count>0) {
			System.out.println("Kadai Vegetable        "+Kadai_vegatable_count+" x "+Kadai_vegatable_price+" = "+(Kadai_vegatable_count*Kadai_vegatable_price));
		}
		
		if(Butter_naan_count>0) {
			System.out.println("Butter Naan            "+Butter_naan_count+" x "+Butter_naan_price+" = "+(Butter_naan_count*Butter_naan_price));
		}
		if(Tandoori_roti_count>0) {
			System.out.println("Tandoori Roti          "+Tandoori_roti_count+" x "+Tandoori_roti_price+" = "+(Tandoori_roti_count*Tandoori_roti_price));
		}
		if(Garlic_naan_count>0) {
			System.out.println("Garlic Naan            "+Garlic_naan_count+" x "+Garlic_naan_price+" = "+(Garlic_naan_count*Garlic_naan_price));
		}
		
		if(cold_coffee_count>0) {
			System.out.println("Cold Coffee            "+cold_coffee_count+" x "+cold_coffee_price+" = "+(cold_coffee_count*cold_coffee_price));
		}
		if(Masala_chai_count>0) {
			System.out.println("Masala Chai            "+Masala_chai_count+" x "+Masala_chai_price+" = "+(Masala_chai_count*Masala_chai_price));
		}
		if(Fresh_lime_soda_count>0) {
			System.out.println("Fresh Lime Soda        "+Fresh_lime_soda_count+" x "+Fresh_lime_soda_price+" = "+(Fresh_lime_soda_count*Fresh_lime_soda_price));
		}
		if(Mango_lassi_count>0) {
			System.out.println("Mango Lassi            "+Mango_lassi_count+" x "+Mango_lassi_price+" = "+(Mango_lassi_count*Mango_lassi_price));
		}
		
		if(Gulab_jamun_count>0) {
			System.out.println("Gulab Jamun            "+Gulab_jamun_count+" x "+Gulab_jamun_price+" = "+(Gulab_jamun_count*Gulab_jamun_price));
		}
		if(Ice_cream_count>0) {
			System.out.println("Ice Cream              "+Ice_cream_count+" x "+Ice_cream_price+" = "+(Ice_cream_count*Ice_cream_price));
		}
		if(Rasmalai_count>0) {
			System.out.println("Rasmalai               "+Rasmalai_count+" x "+Rasmalai_price+" = "+(Rasmalai_count*Rasmalai_price));
		}
		if(Brownie_count>0) {
			System.out.println("Brownie                "+Brownie_count+" x "+Brownie_price+" = "+(Brownie_count*Brownie_price));
		}
		
		System.out.println("-----------------------------------------");
		System.out.println("TOTAL BILL : Rs. "+bill);
		System.out.println("=========================================");
		System.out.println("Thank you, visit again!");
		
		sc.close();
	}

}
