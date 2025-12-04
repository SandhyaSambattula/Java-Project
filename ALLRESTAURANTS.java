import java.util.*;


class A
{	
	static final String red = "\u001B[31m";
	static final String green  = "\u001B[32m";
	static final String  magenta = "\u001B[95m";
	static final String blue = "\u001B[34m";
	static final String purple = "\u001B[35m";
	static final String cyan = "\u001B[36m";
	static final String black = "\u001B[30m";
	static final String yellow = "\u001B[93m";
    	static final String white = "\033[0;37m";

	//color reset
	static final String reset = "\u001B[0m";
		
	//bright colors
    	static final String redbr = "\033[0;91m";  
    	static final String greenbr = "\033[0;92m"; 
    	static final String whitebr = "\033[0;97m";
	
	//Background colors
	static final String bwhite = "\u001B[107m";
	static String bgreen="\u001B[42m";
	static String byellow="\u001B[43m";
	static String bblue="\u001B[44m";
	static String bpurple="\u001B[45m";
	static String bcyan="\u001B[46m";
	static String change="\u001B[7m";
	static String thick="\u001B[1m";


	//background color reset
	static String breset = "\u001B[49m";

	//underline
	static final String ul = "\u001B[4m";

	//underline reset
	static final String rstul = "\u001B[24m";

	//blinking 
	static final String blink="\u001B[5m";

	//reset blinking
	static final String rstblink = "\u001B[0m";

	//italic
	static final String ital = "\u001B[3m";
}



class MehfilRestaurant
{
	static Scanner sc=new Scanner(System.in);
	double bill=0;
	double CC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*260);
	}
	double C65(int quantity)
	{
		System.out.println(quantity);
		return (quantity*260);
	}
	double CD(int quantity)
	{
		System.out.println(quantity);
		return (quantity*270);
	}
	double CM(int quantity)
	{
		System.out.println(quantity);
		return (quantity*270);
	}
	double TC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*240);
	}

	double CBS(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}
	double CBF(int quantity)
	{
		System.out.println(quantity);
		return (quantity*250);
	}
	double SCB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*330);
	}
	double CBFA(int quantity)
	{
		System.out.println(quantity);
		return (quantity*600);
	}
	double MBS(int quantity)
	{
		System.out.println(quantity);
		return (quantity*170);
	}
	double MBF(int quantity)
	{
		System.out.println(quantity);
		return (quantity*280);
	}
	double SMB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*370);
	}
	double PB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*230);
	}
	double VFR(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}
	double VBFA(int quantity)
	{
		System.out.println(quantity);
		return (quantity*450);
	}

	double VN(int quantity)
	{
		System.out.println(quantity);
		return (quantity*100);
	}
	double EN(int quantity)
	{
		System.out.println(quantity);
		return (quantity*120);
	}
	double CN(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}

	double AF(int quantity)
	{
		System.out.println(quantity);
		return (quantity*180);
	}
	double CFDW(int quantity)
	{
		System.out.println(quantity);
		return (quantity*180);
	}
	double CPDW(int quantity)
	{
		System.out.println(quantity);
		return (quantity*180);
	}
	double LP(int quantity)
	{
		System.out.println(quantity);
		return (quantity*190);
	}

	double DC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}
	double TU(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}
	double PP(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}
	void menu()
	{

System.out.println();
System.out.println(A.blink+A.red+"\t\t\t\t\t\t\t                                 ...,,,,,,,,,...                                ");
System.out.println("\t\t\t\t\t\t\t                         .,,,,,,,,,,*********,,,,,,,,,,..                       ");
System.out.println("\t\t\t\t\t\t\t                   .,,,,,,***,..                 ..,,*,,,,,,,.                  ");
System.out.println("\t\t\t\t\t\t\t                .,,,,**,.                               ..,,,,,,.               ");
System.out.println("\t\t\t\t\t\t\t               .,,*,                                         ,,,,.              ");
System.out.println("\t\t\t\t\t\t\t             .,,,*,.###%&%%%%,            .%%%%%%%##,. *(/.   ,,,,,.            ");
System.out.println("\t\t\t\t\t\t\t         .,,,,**,.     .%#(%%&,           &#(%%%*.              .,,,,,,.        ");
System.out.println("\t\t\t\t\t\t\t        .,,,*.         .%#,/%%%,    #########%%%####(*.            .,,,,.       ");
System.out.println("\t\t\t\t\t\t\t        .,,,,.         .%#..*%%%*      .#####%%%*..,*###(.          ,,,,.       ");
System.out.println("\t\t\t\t\t\t\t        .,,,,.         .%#.  *%%%,     ######%%%*    (###/.         ,,,,.       ");
System.out.println("\t\t\t\t\t\t\t        .,,,,.         .%#.   *%%&*.  #%#####%%%*.   ####*.         ,,,,.       ");
System.out.println(A.blue+"\t\t\t\t\t\t\t        .,,,,.         .%#.    ,%%%*.(&*#####%&%/*(###/,.           ,,,,.       ");
System.out.println("\t\t\t\t\t\t\t        .,,,,.         .%#.     *%%%#%,.#####%%%/(##(,              ,,,,.       ");
System.out.println("\t\t\t\t\t\t\t        .,,,,.         ,%%*.     ,%%%*..####(%%%*..###(.            ,,,,.       ");
System.out.println("\t\t\t\t\t\t\t        .,,,,.     .(#######(#.   ,#,. .#%%%###########*.           ,,,,.       ");
System.out.println("\t\t\t\t\t\t\t        .,,,,,,.                       .####,      .####*.*#,    .,,,,*,        ");
System.out.println("\t\t\t\t\t\t\t           .,,,,,,.                 ##########%%.   ,(####/,. .,,,,*.           ");
System.out.println("\t\t\t\t\t\t\t              .,,,,.                                   ..    .,,,,.             ");
System.out.println("\t\t\t\t\t\t\t               .,,,,,,.                                   .,,,,,,               ");
System.out.println("\t\t\t\t\t\t\t                 .,*,,,,,,,..                      ..,,,,,,,**..                ");
System.out.println("\t\t\t\t\t\t\t                      .,,*,,,,,,,,,,,,,,,,,,,,,,,,,,,**,...                     ");
System.out.println("\t\t\t\t\t\t\t                             ...,,,,********,,,....                             "+A.reset+A.rstblink);
System.out.println();




System.out.println();

		System.out.println();
		System.out.println("MENU");
		System.out.println(A.cyan+"Press \n1 for STARTERS, 2 for BIRYANI, 3 for NOODLES, 4 for SEA FOOD, 5 for BEVERAGES"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t|                               |"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t|              MENU             |"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t|                               |"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t|           1. STARTERS         |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t|           2. BIRYANI          |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t|           3. NOODLES          |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t|           4. SEA FOOD         |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t\t\t\t|           5. BEVERAGES        |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println();
		int n=sc.nextInt();
		if(n==1)
		{
			System.out.println();
			System.out.println("STARTERS");
			System.out.println();

System.out.println(A.blink+"\t\t\t\t                 .:.                    				");                    
System.out.println("\t\t\t\t              ..::.                                         	");
System.out.println("\t\t\t\t              .::..                                         	");
System.out.println("\t\t\t\t              .::.     ..                                   	");
System.out.println("\t\t\t\t              .::.    .:.                                   	");	
System.out.println("\t\t\t\t          ... .::..  .::.                                   	");
System.out.println("\t\t\t\t         .:.  ..::.  .::.                                   	");
System.out.println("\t\t\t\t         .:.   ..::. .::.                                   	");
System.out.println("\t\t\t\t         .::.    :::. .::.                                  	");
System.out.println("\t\t\t\t         ..::.   .::. ..::.                                 	");
System.out.println("\t\t\t\t           .:.   .::   .::.                                 	");
System.out.println("\t\t\t\t           .:.  .:.   .::.                                  	");
System.out.println("\t\t\t\t        .....  ..   ..:.                                    	"+A.rstblink);
System.out.println(A.red+"\t\t\t\t              ..-=-:..                                      	");
System.out.println("\t\t\t\t      ...:::*%%#%*#*#%%*:.                                  	");
System.out.println("\t\t\t\t   .+%%%#%#++#******#+=-=%#.                                	");
System.out.println("\t\t\t\t .*%#=+%%=+%#*===+%%****+=*#%=.                             	");
System.out.println("\t\t\t\t.#%+=***+*%%%++*###=-*=#%#*+++##.                           	");	
System.out.println("\t\t\t\t+%+=#%#**#%%*+****++*+*%%*=++*+*##:                         	");
System.out.println("\t\t\t\t%#=*%@%%#*%#**##%*#***###+==+%%=:=#%:                       	");
System.out.println("\t\t\t\t*+=+*%%######%####*+*+**#*%*+*%=+*+=*%=:.                   	");
System.out.println("\t\t\t\t*%*%#*####%%%%%#####*#%##++%#*++#*=#=-=+#%#*-..     -*#%#=. 	");
System.out.println("\t\t\t\t:%%*###%%%%%%%%%%#####%%#**#*#*#%#*%*###*==-+==++++=--====*=	");
System.out.println("\t\t\t\t -%%*+*#**##%@%%%#####**####%##**###******#*#**#*+=#*++==+*%	");
System.out.println("\t\t\t\t  .=%%##+*#*#%%%#%#######%*#*#**##%%%%%%%%%%%%%##****+*+*+*-	");
System.out.println("\t\t\t\t     :#%%%#**%*#+**+*+***#%%%%%%%#=:.         *%%%%++=+***#+	");
System.out.println("\t\t\t\t        .:=+#%%%#%%%%%%%#+=-:..  					"+A.reset);              
System.out.println();
System.out.println();


			System.out.println(A.purple+"1. Chilli Chicken - RS.260\n2. Chicken 65 - RS.260\n3. Chicken Drumsticks - RS.270\n4. Chicken Majestic - RS.270\n5. Tandoori Chicken - RS.240"+A.reset);
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+CC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+C65(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+CD(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+CM(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==5)
			{
				System.out.println("Enter your quantity");
				bill=bill+TC(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==2)
		{
			System.out.println();
			System.out.println(A.red+"1. Chicken Biryani Single - RS.150\n2. Chicken Biryani Full - RS.250\n3. Special Chicken Biryani - RS.330\n4. Chicken Biryani Family - RS.600\n5. Mutton Biryani Single - RS.170\n6. Mutton Biryani Full - RS.280\n7. Special Mutton Biryani - RS.370\n8. Paneer Biryani - RS.230\n9. Veg Fried Rice - RS.150\n10. Veg Biryani Family - RS.450"+A.reset);
			
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+CBS(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+CBF(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+SCB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+CBFA(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==5)
			{
				System.out.println("Enter your quantity");
				bill=bill+MBS(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==6)
			{
				System.out.println("Enter your quantity");
				bill=bill+MBF(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==7)
			{
				System.out.println("Enter your quantity");
				bill=bill+SMB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==8)
			{
				System.out.println("Enter your quantity");
				bill=bill+PB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==9)
			{
				System.out.println("Enter your quantity");
				bill=bill+VFR(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==10)
			{
				System.out.println("Enter your quantity");
				bill=bill+VBFA(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==3)
		{
			System.out.println();
			System.out.println(A.yellow+"1. Veg Noodles - RS.100\n2. Egg Noodles - RS.120\n3. Chicken Noodles- RS.150"+A.reset);
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+VN(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+EN(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+CN(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==4)
		{
			System.out.println();
			System.out.println(A.magenta+"1. Apollo Fish - RS.180\n2. Chilly Fish Dry/Wet - RS.180\n3. Chilly Prawns Dry/Wet - RS.180\n4. Loose Prawns - RS.190"+A.reset);
		
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+AF(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+CFDW(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+CPDW(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+LP(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==5)
		{
			System.out.println();
			System.out.println(A.blue+"1. Diet Coke - RS.25\n2. Thums Up - RS.25\n3. Pepsi - RS.25"+A.reset);
		
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+DC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+TU(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+PP(sc.nextInt());	
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else
		{
			System.out.println();
			System.out.println();
			System.out.println(A.red+"Invalid Input!!\nPlease enter valid option..."+A.reset);
			menu();
		}

		System.out.println();
		System.out.println(A.cyan+"Press\n1. another selection\n2. billing\nAny other number to exit"+A.reset);
		System.out.println();
		int b=sc.nextInt();
		if(b==1)
		{
			System.out.println();
			menu();
		}
		else if(b==2)
		{
			if(bill>0)
			{
				System.out.println();
				billing(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("No orders selected");
			}

		}
		else
		{
			System.out.println();
			System.out.println();
			System.out.println("Thank you! Visit again...");
		}

	}
	void billing(double bill)
	{
		System.out.println("Your bill :"+bill);
		double gst=bill*(0.15);
		System.out.printf("GST Tax : %.2f ",gst);
		System.out.println();
		double DC=bill*0.09;
		System.out.printf("Delivery Charges : %.2f ",DC);
		System.out.println();
		double discount=bill*0.05;
		System.out.printf("Discount on order : %.2f",discount);
		System.out.println();
		System.out.printf("Total Amount : %.2f",(bill+gst+DC-discount));
		System.out.println();
	}

}
class ParadiseRestaurant
{
	Scanner sc=MehfilRestaurant.sc;
	double bill=0;
	double CB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*210);
	}
	double MB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*250);
	}
	double CBFP(int quantity)
	{
		System.out.println(quantity);
		return (quantity*530);
	}
	double MBFP(int quantity)
	{
		System.out.println(quantity);
		return (quantity*570);
	}	
	double SCB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*330);
	}
	double SMB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*370);
	}
	double VB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*200);
	}
	double VBFP(int quantity)
	{
		System.out.println(quantity);
		return (quantity*380);
	}
	double VBSP(int quantity)
	{
		System.out.println(quantity);
		return (quantity*570);
	}
	double CC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*260);
	}
	double C65(int quantity)
	{
		System.out.println(quantity);
		return (quantity*250);
	}
	double PC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*260);
	}
	double P65(int quantity)
	{
		System.out.println(quantity);
		return (quantity*230);
	}
	double VM(int quantity)
	{
		System.out.println(quantity);
		return (quantity*180);
	}


	double DKM(int quantity)
	{
		System.out.println(quantity);
		return (quantity*99);
	}
	double QKM(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}
	double GJ(int quantity)
	{
		System.out.println(quantity);
		return (quantity*109);
	}
	double GKH(int quantity)
	{
		System.out.println(quantity);
		return (quantity*129);
	}
	double CHB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*120);
	}
	double IC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}
	double PK(int quantity)
	{
		System.out.println(quantity);
		return (quantity*119);
	}


	double CTK(int quantity)
	{
		System.out.println(quantity);
		return (quantity*240);
	}
	double TCH(int quantity)
	{
		System.out.println(quantity);
		return (quantity*220);
	}
	double TCF(int quantity)
	{
		System.out.println(quantity);
		return (quantity*400);
	}
	double CGK(int quantity)
	{
		System.out.println(quantity);
		return (quantity*240);
	}
	double DC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}
	double TU(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}
	double PP(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}
	void menu()
	{

			//PARADISE PHOTO
		System.out.println();
		System.out.println();
System.out.println(A.cyan+A.blink+"\t\t\t\t      :::::::::           :::        :::::::::           :::        :::::::::       :::::::::::       ::::::::       :::::::::: ");
System.out.println("\t\t\t\t     :+:    :+:        :+: :+:      :+:    :+:        :+: :+:      :+:    :+:          :+:          :+:    :+:      :+:         ");
System.out.println("\t\t\t\t    +:+    +:+       +:+   +:+     +:+    +:+       +:+   +:+     +:+    +:+          +:+          +:+             +:+          ");
System.out.println("\t\t\t\t   +#++:++#+       +#++:++#++:    +#++:++#:       +#++:++#++:    +#+    +:+          +#+          +#++:++#++      +#++:++#      ");
System.out.println("\t\t\t\t  +#+             +#+     +#+    +#+    +#+      +#+     +#+    +#+    +#+          +#+                 +#+      +#+            ");
System.out.println("\t\t\t\t #+#             #+#     #+#    #+#    #+#      #+#     #+#    #+#    #+#          #+#          #+#    #+#      #+#             ");
System.out.println("\t\t\t\t###             ###     ###    ###    ###      ###     ###    #########       ###########       ########       ##########       "+A.reset);


		
		System.out.println();
		System.out.println();
		System.out.println(A.cyan+" Press \n1 for BIRYANIS, 2 for STARTERS, 3 for KEBABS, 4 for DESSERTS, 5 for BEVERAGES");
		System.out.println();
		
		System.out.println(A.red+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|                               |"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|              MENU             |"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|                               |"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|           1. BIRYANIS         |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|           2. STARTERS         |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|           3. KEBABS           |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|           4. DESSERTS         |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|           5. BEVERAGES        |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);

		int n=sc.nextInt();
		if(n==1)
		{
			System.out.println();
			System.out.println(A.purple+"1. Chicken Biryani - RS.210\n2. Mutton Biryani - RS.250\n3. Chicken Family Pack - RS.530\n4. Mutton Family Pack - RS.570\n5. Special Chicken Biryani - RS.330\n6. Special Mutton Biryani - RS.370\n7. Veg Biryani - RS.200\n8. Veg Family Pack - RS.380\n9. Veg Supreme Pack - RS.570"+A.reset);
			
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+CB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+MB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+CBFP(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+MBFP(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==5)
			{
				System.out.println("Enter your quantity");
				bill=bill+SCB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==6)
			{
				System.out.println("Enter your quantity");
				bill=bill+SMB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==7)
			{
				System.out.println("Enter your quantity");
				bill=bill+VB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==8)
			{
				System.out.println("Enter your quantity");
				bill=bill+VBFP(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==9)
			{
				System.out.println("Enter your quantity");
				bill=bill+VBSP(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}

				
		}
		else if(n==2)
		{
			System.out.println();
			System.out.println(A.red+"1. Chilli Chicken - RS.260\n2. Chicken 65 - RS.250\n3. Pepper Chicken - RS.260\n4. Paneer 65 - RS.230\n5. Veg Manchurian - RS.180"+A.reset);

			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+CC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+C65(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+PC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+P65(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==5)
			{
				System.out.println("Enter your quantity");
				bill=bill+VM(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}


		}
		else if(n==3)
		{
			System.out.println();
			System.out.println(A.blue+"1. Chicken Tikka Kebab - RS.240\n2. Tandoori Chicken(Half) - RS.220 \n3. Tandoori Chicken(Full) - RS.400\n4. Chicken Garlic Kebab - RS.240"+A.reset);
			
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+CTK(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+TCH(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+TCF(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+CGK(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}

		}
		else if(n==4)
		{
			System.out.println();
			System.out.println(A.green+"1. Double Ka Meetha - RS.99\n2. Qubani Ka Meetha - RS.150\n3. Gulab Jamun - RS.109\n4. Gajar Ka Halwa - RS.129\n5. Chocolate Brownie - RS.120\n6. Ice Cream - RS.149\n7. Pot Kulfi - RS.119"+A.reset);
			
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+DKM(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+QKM(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+GJ(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+GKH(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==5)
			{
				System.out.println("Enter your quantity");
				bill=bill+CHB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==6)
			{
				System.out.println("Enter your quantity");
				bill=bill+IC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==7)
			{
				System.out.println("Enter your quantity");
				bill=bill+PK(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
				

		
		
		}
		else if(n==5)
		{
			System.out.println();
			System.out.println(A.magenta+"1. Diet Coke - RS.25\n2. Thums Up - RS.25\n3. Pepsi - RS.25"+A.reset);
		
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+DC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+TU(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+PP(sc.nextInt());	
				System.out.println(bill);
			}
			else
			{
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
				
				
		}
		else
		{
			System.out.println();
			System.out.println();
			System.out.println("Invalid Input!!\nPlease enter valid option...");
			menu();
		}

		System.out.println();
		System.out.println(A.cyan+"Press\n1. another selection\n2. billing\nAny other number to exit"+A.reset);
		int d=sc.nextInt();
		System.out.println();
		if(d==1)
		{
			System.out.println();
			menu();
		}
		else if(d==2)
		{
			if(bill>0)
			{
				System.out.println();
				billing(bill);
			}
			else
			{
				System.out.println();
				System.out.println("No orders selected");
			}

		}
		else
		{
			System.out.println();
			System.out.println();
			System.out.println();
			System.out.println("Thank you! Visit again...");
		}



	}
	void billing(double bill)
	{
		System.out.println("Your bill : "+bill);
		double gst=bill*(0.15);
		System.out.printf("GST Tax : %.2f ",gst);
		System.out.println();
		double DC=bill*0.09;
		System.out.printf("Delivery Charges : %.2f ",DC);
		System.out.println();
		double discount=bill*0.05;
		System.out.printf("Discount on order : %.2f",discount);
		System.out.println();
		System.out.printf("Total Amount : %.2f",(bill+gst+DC-discount));
		System.out.println();
	}
}
class BawarchiRestaurant
{
	Scanner sc=MehfilRestaurant.sc;
	double bill=0;
	double CP(int quantity)
	{
		System.out.println(quantity);
		return (quantity*200);
	}
	double P65(int quantity)
	{
		System.out.println(quantity);
		return (quantity*200);
	}
	double VM(int quantity)
	{
		System.out.println(quantity);
		return (quantity*180);
	}
	double GM(int quantity)
	{
		System.out.println(quantity);
		return (quantity*180);
	}
	double G65(int quantity)
	{
		System.out.println(quantity);
		return (quantity*180);
	}

	double CN(int quantity)
	{
		System.out.println(quantity);
		return (quantity*180);
	}
	double CFR(int quantity)
	{
		System.out.println(quantity);
		return (quantity*180);
	}
	double ZR(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}
	double EN(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}
	double VN(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}
	double CR(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}

	double MBF(int quantity)
	{
		System.out.println(quantity);
		return (quantity*300);
	}
	double CBF(int quantity)
	{
		System.out.println(quantity);
		return (quantity*270);
	}
	double FB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*270);
	}
	double EB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}
	double VB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*150);
	}

	double BN(int quantity)
	{
		System.out.println(quantity);
		return (quantity*30);
	}
	double PN(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}
	double TR(int quantity)
	{
		System.out.println(quantity);
		return (quantity*20);
	}
	double RR(int quantity)
	{
		System.out.println(quantity);
		return (quantity*20);
	}

	double BC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*270);
	}
	double KC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*270);
	}
	double HC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*270);
	}
	double BSC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*300);
	}

	double KMC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*270);
	}
	double MMC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*300);
	}
	double MMB(int quantity)
	{
		System.out.println(quantity);
		return (quantity*300);
	}
	double BSMC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*300);
	}

	double RS(int quantity)
	{
		System.out.println(quantity);
		return (quantity*80);
	}
	double GJ(int quantity)
	{
		System.out.println(quantity);
		return (quantity*80);
	}
	double DKM(int quantity)
	{
		System.out.println(quantity);
		return (quantity*80);
	}
	double GKH(int quantity)
	{
		System.out.println(quantity);
		return (quantity*80);
	}
	double KKK(int quantity)
	{
		System.out.println(quantity);
		return (quantity*80);
	}

	double DC(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}
	double TU(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}
	double PP(int quantity)
	{
		System.out.println(quantity);
		return (quantity*25);
	}	
	void menu()
	{
		
		System.out.println();
		System.out.println();
		System.out.println();		

System.out.println(A.magenta+A.blink+"\t\t\t\t\t\t\t.S_SSSs     .S_SSSs     .S     S.    .S_SSSs     .S_sSSs      sSSs   .S    S.    .S  ");
System.out.println("\t\t\t\t\t\t\t.SS~SSSSS   .SS~SSSSS   .SS     SS.  .SS~SSSSS   .SS~YS%%b    d%%SP  .SS    SS.  .SS  ");
System.out.println("\t\t\t\t\t\t\tS%S   SSSS  S%S   SSSS  S%S     S%S  S%S   SSSS  S%S   `S%b  d%S'    S%S    S%S  S%S  ");
System.out.println("\t\t\t\t\t\t\tS%S    S%S  S%S    S%S  S%S     S%S  S%S    S%S  S%S    S%S  S%S     S%S    S%S  S%S  ");
System.out.println("\t\t\t\t\t\t\tS%S SSSS%P  S%S SSSS%S  S%S     S%S  S%S SSSS%S  S%S    d*S  S&S     S%S SSSS%S  S&S  ");
System.out.println("\t\t\t\t\t\t\tS&S  SSSY   S&S  SSS%S  S&S     S&S  S&S  SSS%S  S&S   .S*S  S&S     S&S  SSS&S  S&S  ");
System.out.println("\t\t\t\t\t\t\tS&S    S&S  S&S    S&S  S&S     S&S  S&S    S&S  S&S_sdSSS   S&S     S&S    S&S  S&S  ");
System.out.println("\t\t\t\t\t\t\tS&S    S&S  S&S    S&S  S&S     S&S  S&S    S&S  S&S~YSY%b   S&S     S&S    S&S  S&S  ");
System.out.println("\t\t\t\t\t\t\tS*S    S&S  S*S    S&S  S*S     S*S  S*S    S&S  S*S   `S%b  S*b     S*S    S*S  S*S  ");
System.out.println("\t\t\t\t\t\t\tS*S    S*S  S*S    S*S  S*S  .  S*S  S*S    S*S  S*S    S%S  S*S.    S*S    S*S  S*S  ");
System.out.println("\t\t\t\t\t\t\tS*S SSSSP   S*S    S*S  S*S_sSs_S*S  S*S    S*S  S*S    S&S   SSSbs  S*S    S*S  S*S  ");
System.out.println("\t\t\t\t\t\t\tS*S  SSY    SSS    S*S  SSS~SSS~S*S  SSS    S*S  S*S    SSS    YSSP  SSS    S*S  S*S  ");
System.out.println("\t\t\t\t\t\t\tSP                 SP                       SP   SP                         SP   SP   ");
System.out.println("\t\t\t\t\t\t\tY                  Y                        Y    Y                          Y    Y 	  "+A.reset);

		System.out.println();	
		System.out.println();	
	
		System.out.println(A.cyan+"Press \n1 for Chinese Veg Cuisine, 2 for Rice & Noodles, 3 for Hyderabad Biryani, 4 for Roti & Naan, 5 for Chicken Curries, 6 for Mutton Curries, 7 for Dessert, 8 for Beverages");
		
		System.out.println(A.red+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|                               |"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|              MENU             |"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|                               |"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|     1. CHINESE VEG CUISINE    |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|     2. RICE & NOODLES         |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|     3. HYDERABAD BIRYANI      |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|     4. ROTI & NAAN            |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|     5. CHICKEN CURRIES        |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|     6. MUTTON CURRIES         |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|     7. DESSERTS               |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);
		System.out.println(A.red+"\t\t\t\t\t\t\t\t|     8. BEVERAGES              |"+A.reset);
		System.out.println(A.cyan+"\t\t\t\t\t\t\t\t---------------------------------"+A.reset);



		System.out.println();
		int n=sc.nextInt();
		if(n==1)
		{
			System.out.println();
			System.out.println(A.purple+"1. Chilly Paneer - RS.200\n2. Paneer 65 - RS.200\n3. Vegetable Manchuria - RS.180\n4. Gobi Manchuria - RS.180\n5. Gobi 65 - RS.180"+A.reset);
			
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+CP(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+P65(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+VM(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+GM(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==5)
			{
				System.out.println("Enter your quantity");
				bill=bill+G65(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==2)
		{
			System.out.println();
			System.out.println(A.red+"1. Chicken Noodles - RS.180\n2. Chicken Fried Rice - RS.180\n3. Zeera Rice - RS.150\n4. Egg Noodles - RS.150\n5. Veg Noodles - RS.150\n6. Curd Rice - RS.150"+A.reset);
		
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+CN(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+CFR(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+ZR(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+EN(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==5)
			{
				System.out.println("Enter your quantity");
				bill=bill+VN(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==6)
			{
				System.out.println("Enter your quantity");
				bill=bill+CR(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==3)
		{
			System.out.println();
			System.out.println(A.blue+"1. Mutton Biryani Full - RS.300\n2. Chicken Biryani - RS.270\n3. Fish Biryani - RS.270\n4. Egg Biryani - RS.150\n5. Veg Biryani - RS.150"+A.reset);
	
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+MBF(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+CBF(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+FB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+EB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==5)
			{
				System.out.println("Enter your quantity");
				bill=bill+VB(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==4)
		{
			System.out.println();
			System.out.println(A.green+"1. Butter Naan - RS.30\n2. Plain Naan - RS.25\n3. Tandoor Roti - RS.20\n4. Rumali Roti - RS.20"+A.reset);
			
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+BN(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+PN(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+TR(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+RR(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==5)
		{
			System.out.println();
			System.out.println(A.yellow+"1. Butter Chicken - RS.270\n2. Kadai Chicken - RS.270\n3. Hyderabadi Chicken - RS.270\n4. Bawarchi Spl Chicken Curry - RS.300"+A.reset);
			
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+BC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+KC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+HC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+BSC(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==6)
		{
			System.out.println();
			System.out.println(A.purple+"1. Kheema Masala Curry - RS.270\n2. Mutton Masala Curry - RS.300\n3. Methi Mutton With Bone - RS.300\n4. Bawarchi Special Mutton Curry - RS.300"+A.reset);
			
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+KMC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+MMC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+MMB(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+BSMC(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==7)
		{
			System.out.println();
			System.out.println(A.magenta+"1. Rasmalai - RS.80\n2. Gulab Jamun - RS.80\n3. Double Ka Meetha - RS.80\n4. Gajar Ka Halwa - RS.80\n5. Kadhu Ka Kheer - RS.80"+A.reset);
			
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+RS(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+GJ(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+DKM(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==4)
			{
				System.out.println("Enter your quantity");
				bill=bill+GKH(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==5)
			{
				System.out.println("Enter your quantity");
				bill=bill+KKK(sc.nextInt());
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
		}
		else if(n==8)
		{
			System.out.println();
			System.out.println(A.yellow+"1. Diet Coke - RS.25\n2. Thums Up - RS.25\n3. Pepsi - RS.25"+A.reset);
		
			System.out.println();
			int s=sc.nextInt();
			if(s==1)
			{
				System.out.println("Enter your quantity");
				bill=bill+DC(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==2)
			{
				System.out.println("Enter your quantity");
				bill=bill+TU(sc.nextInt());
				System.out.println(bill);
			}
			else if(s==3)
			{
				System.out.println("Enter your quantity");
				bill=bill+PP(sc.nextInt());	
				System.out.println(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("Invalid Input!!\nPlease enter valid option...");
				menu();
			}
				
				
		}
		else
		{
			System.out.println();
			System.out.println();
			System.out.println("Invalid Input!!\nPlease enter valid option...");
			menu();
		}


		System.out.println();
		System.out.println(A.cyan+"Press\n1. Another Selection\n2. Billing\nAny other number to Exit"+A.reset);
		System.out.println();
		int a=sc.nextInt();
		if(a==1)
		{
			System.out.println();
			menu();
		}
		else if(a==2)
		{
			if(bill>0)
			{
				System.out.println();
				billing(bill);
			}
			else
			{
				System.out.println();
				System.out.println();
				System.out.println("No orders selected");
			}

		}
		else
		{
			System.out.println();
			System.out.println();
			System.out.println();
			System.out.println("Thank you! Visit again...");
		}



	}
	void billing(double bill)
	{
		System.out.println("Your bill :"+bill);
		double gst=bill*(0.15);
		System.out.printf("GST Tax : %.2f ",gst);
		System.out.println();
		double DC=bill*0.09;
		System.out.printf("Delivery Charges : %.2f ",DC);
		System.out.println();
		double discount=bill*0.05;
		System.out.printf("Discount on order : %.2f",discount);
		System.out.println();
		System.out.printf("Total Amount : %.2f",(bill+gst+DC-discount));
		System.out.println();
	}
	
}
		

						// RESTAURANTS
	
class Restaurants
{
	Scanner sc=MehfilRestaurant.sc;
	void Restaurant()
	{
		System.out.println("From Which RESTAURANT do you want to order??");
		System.out.println("1. Mehfil Restaurant\n2. Paradise Restaurant\n3. Bawarchi Restaurant");
		System.out.println();
		int n=sc.nextInt();
		System.out.println();
		if(n==1)
		{
			MehfilRestaurant x = new MehfilRestaurant();
			x.menu();
		}
		else if(n==2)
		{
			ParadiseRestaurant y = new ParadiseRestaurant();
			y.menu();
			
			
		}
		else if(n==3)
		{
			BawarchiRestaurant z =new BawarchiRestaurant();
			z.menu();
		}
		else
		{
			System.out.println();
			System.out.println("Invalid Input!!\nPlease try again...");
			Restaurant();
		}
	}
}

	
							// ZOMATO


class Zomato
{
	static Scanner sc=new Scanner(System.in);
	private String userName="CVCORP";
	private String password="CVCORP123";
	private String phNo="+91 9999956789";
	void setUserName(String userName)
	{
		this.userName=userName;
	}
	void setPassword(String password)
	{
		if(password.length()>=8)
		{
			this.password=password;
		}
		else
		{
			System.out.println(A.red+"Invalid password"+A.reset);
			System.out.println(A.red+"Please enter valid password!"+A.reset);
			System.out.println(A.green+"Enter your password: "+A.reset);
			setPassword(sc.next());
		}	
	}
	void setPhoneNumber(String phNo)
	{
		if(phNo.length()==10)
		{
			this.phNo=phNo;
			System.out.println();
			otp();
			System.out.println(A.blink+A.blue+"\t\t\t\t\t\t--------------------------------SIGN UP Successfull--------------------------------"+A.reset+A.rstblink);
			System.out.println(A.purple+"\t\t\t\t\t\t\t\t\tProceed to login..."+A.reset);
		}
		else
		{
			System.out.println(A.red+"Invalid Mobile number"+A.reset);
			System.out.println(A.red+"Please enter valid Mobile number!"+A.reset);
			setPhoneNumber(sc.next());
		}
	}


	void otp()
	{
		int a=(int)(Math.random()*(9999-1001+1)+1001);

		System.out.println(A.blue+"OTP sent to your registered mobile number"+A.reset);
		System.out.println();
		try
		{
		Thread.sleep(10000);
		System.out.println(A.blue+"your OTP: "+a+A.reset);
		}
		catch(InterruptedException e)
		{
		}
		System.out.println();
		System.out.println(A.green+"Enter your OTP: "+A.reset);
		int b=sc.nextInt();

		if(b==a)
		{
			System.out.println();
			System.out.println(A.purple+"OTP is correct"+A.reset);
		}
		else
		{
			System.out.println();
			System.out.println(A.red+"OTP is Incorrect"+A.reset);
			System.out.println(A.red+"Press 1 to Resend OTP"+A.reset);
			//timer
			while(true)
			{
				int l=sc.nextInt();
				if(l==1)
				{
					
					otp();
					break;
				}
				else
				{
					System.out.println(A.red+A.blink+"Invalid Option"+A.reset);
					System.out.println(A.red+"Please enter valid option"+A.reset);
				}
			}
		}
	}
		
			
	
		
	void signup()
	{
		while(true)
		{
			System.out.println(A.green+"Enter your Username : "+A.reset);
			String userName=sc.next();
			this.userName=userName;
			System.out.println();
			System.out.println(A.blink+A.purple+"Password must contain 8 characters"+A.reset+A.rstblink );
			System.out.println(A.green+"Enter your Password : "+A.reset);
			setPassword(sc.next());
			
			System.out.println();
			System.out.println(A.blink+A.purple+"Mobile Number must contain 10 digits"+A.reset+A.rstblink);
			System.out.println(A.green+"Enter your Mobile Number :");
			System.out.print(A.green+"+91 "+A.reset);
			setPhoneNumber(sc.next());

			System.out.println();
			System.out.println(A.green+"Account Created Successfully..."+A.reset);
			System.out.println();
			System.out.println(A.cyan+"Press \n1 for Login or any other key to Exit"+A.reset);
			System.out.println();
			
			char ch=sc.next().charAt(0);
			if(ch=='1')
			{
				login();
				break;
			}
			else
			{
				break;
			}
		}
	}
	void login()
	{
		System.out.print(A.green+"Enter Username : "+A.reset);
		String Username=sc.next();
		System.out.println();
		System.out.print(A.green+"Enter your Password : "+A.reset);
		String Password=sc.next();
		System.out.println();
		if(Username.equals(userName) && Password.equals(password))
		{
			Restaurants x=new Restaurants();
			x.Restaurant();
		}
		else if(!Username.equals(userName) && !Password.equals(password))
		{
			System.out.println(A.red+"Invalid Username and Invalid Password");
			System.out.println("Please enter Valid Username and Valid Password"+A.reset);
			System.out.println();
			System.out.println("Press \n1 for login again\n2 for forgot");
			int n=sc.nextInt();
			if(n==1)
			{
				login();
			}
			else if(n==2)
			{
				forgot();
			}
			else
			{
				System.out.println(A.red+"Invalid Input"+A.reset);
			}
		}
		else if(!Username.equals(userName))
		{
			System.out.println(A.red+"Invalid Username"+A.reset);
			System.out.println();
			login();
		}
		else
		{
			System.out.println(A.red+"Invalid Password"+A.reset);
			System.out.println();
			System.out.println("Press \n1 for login again\n2 for forgot");
			int n=sc.nextInt();
			if(n==1)
			{
				login();
			}
			else if(n==2)
			{
				forgot();
			}
			else
			{
				System.out.println(A.red+"Invalid Input"+A.reset);
			}
		}	
	}
	void forgot()
	{
		System.out.println(A.green+"Enter your registered mobile number: "+A.reset);
		System.out.print(A.green+"+91 "+A.reset);
		String phoneNumber=sc.next();
		
		if(phoneNumber.equals(this.phNo))
		{
			
			otp();
			System.out.println(A.blue+"1: Reset password" + '\n' + "2: Recovery"+A.reset);
			
			while(true)
			{
				int m=sc.nextInt();
				if(m==1)
				{
					System.out.println(A.blink+A.purple+"Password must contain atleast 8 characters"+A.reset);
					System.out.println(A.green+"Enter your new password: "+A.reset);
					setPassword(sc.next());
					this.password=password;
					System.out.println(A.blue+"Your password changed Succesfully!"+A.reset);
					login(); 
					break;
				}
				else if(m==2)
				{
					System.out.println(A.green+"Your account details are: "+A.reset);
					System.out.println(A.yellow+"userName: "+ this.userName + '\n' +"password: "+ this.password+A.reset);
					login();
					break;
				}
				else
				{
					System.out.println("Invalid Option");
					System.out.println("Please enter valid option");
				}
			}		
		}
		else
		{
			System.out.println(A.red+"Registered mobile number mismatched"+A.reset);
			System.out.print(A.green+"Re-"+A.reset);
			forgot();
		}
			
	}



}
				
			


					// SWIGGY 

class Swiggy
{
	static Scanner sc=new Scanner(System.in);
	private String userName="CVCORP";
	private String password="CVCORP123";
	private String phNo="+91 9999956789";
	void setUserName(String userName)
	{
		this.userName=userName;
	}
	void setPassword(String password)
	{
		if(password.length()>=8)
		{
			this.password=password;
		}
		else
		{
			System.out.println(A.red+"Invalid password"+A.reset);
			System.out.println(A.red+"Please enter valid password!"+A.reset);
			System.out.println(A.green+"Enter your password: "+A.reset);
			setPassword(sc.next());
		}	
	}
	void setPhoneNumber(String phNo)
	{
		if(phNo.length()==10)
		{
			this.phNo=phNo;
			System.out.println();
			otp();
			System.out.println(A.blink+A.blue+"--------------------------------SIGN UP Successfull--------------------------------"+A.reset+A.rstblink);
			System.out.println(A.purple+"\t\t\t\tProceed to login..."+A.reset);
		}
		else
		{
			System.out.println(A.red+"Invalid Mobile number"+A.reset);
			System.out.println(A.red+"Please enter valid Mobile number!"+A.reset);
			setPhoneNumber(sc.next());
		}
	}


	void otp()
	{
		int a=(int)(Math.random()*(9999-1001+1)+1001);

		System.out.println(A.blue+"OTP sent to your registered mobile number"+A.reset);
		System.out.println();
		try
		{
		Thread.sleep(10000);
		System.out.println(A.blue+"your OTP: "+a+A.reset);
		}
		catch(InterruptedException e)
		{
		}
		System.out.println();
		System.out.println(A.green+"Enter your OTP: "+A.reset);
		int b=sc.nextInt();

		if(b==a)
		{
			System.out.println();
			System.out.println(A.purple+"OTP is correct"+A.reset);
		}
		else
		{
			System.out.println();
			System.out.println(A.red+"OTP is Incorrect"+A.reset);
			System.out.println(A.red+"Press 1 to Resend OTP"+A.reset);
			//timer
			while(true)
			{
				int l=sc.nextInt();
				if(l==1)
				{
					
					otp();
					break;
				}
				else
				{
					System.out.println(A.red+A.blink+"Invalid Option"+A.reset);
					System.out.println(A.red+"Please enter valid option"+A.reset);
				}
			}
		}
	}
		
			
	
		
	void signup()
	{
		while(true)
		{
			System.out.println(A.green+"Enter your Username : "+A.reset);
			String userName=sc.next();
			this.userName=userName;
			System.out.println();
			System.out.println(A.blink+A.purple+"Password must contain 8 characters"+A.reset+A.rstblink );
			System.out.println(A.green+"Enter your Password : "+A.reset);
			setPassword(sc.next());
			
			System.out.println();
			System.out.println(A.blink+A.purple+"Mobile Number must contain 10 digits"+A.reset+A.rstblink);
			System.out.println(A.green+"Enter your Mobile Number :");
			System.out.print(A.green+"+91 "+A.reset);
			setPhoneNumber(sc.next());

			System.out.println();
			System.out.println(A.green+"Account Created Successfully..."+A.reset);
			System.out.println();
			System.out.println(A.cyan+"Press \n1 for Login or any other key to Exit"+A.reset);
			System.out.println();
			
			char ch=sc.next().charAt(0);
			if(ch=='1')
			{
				login();
				break;
			}
			else
			{
				break;
			}
		}
	}
	void login()
	{
		System.out.print(A.green+"Enter Username : "+A.reset);
		String Username=sc.next();
		System.out.println();
		System.out.print(A.green+"Enter your Password : "+A.reset);
		String Password=sc.next();
		System.out.println();
		if(Username.equals(userName) && Password.equals(password))
		{
			Restaurants x=new Restaurants();
			x.Restaurant();
		}
		else if(!Username.equals(userName) && !Password.equals(password))
		{
			System.out.println(A.red+"Invalid Username and Invalid Password");
			System.out.println("Please enter Valid Username and Valid Password"+A.reset);
			System.out.println();
			System.out.println("Press \n1 for login again\n2 for forgot");
			int n=sc.nextInt();
			if(n==1)
			{
				login();
			}
			else if(n==2)
			{
				forgot();
			}
			else
			{
				System.out.println(A.red+"Invalid Input"+A.reset);
			}
		}
		else if(!Username.equals(userName))
		{
			System.out.println(A.red+"Invalid Username"+A.reset);
			System.out.println();
			login();
		}
		else
		{
			System.out.println(A.red+"Invalid Password"+A.reset);
			System.out.println();
			System.out.println("Press \n1 for login again\n2 for forgot");
			int n=sc.nextInt();
			if(n==1)
			{
				login();
			}
			else if(n==2)
			{
				forgot();
			}
			else
			{
				System.out.println(A.red+"Invalid Input"+A.reset);
			}
		}	
	}
	void forgot()
	{
		System.out.println(A.green+"Enter your registered mobile number: "+A.reset);
		System.out.print(A.green+"+91 "+A.reset);
		String phoneNumber=sc.next();
		
		if(phoneNumber.equals(this.phNo))
		{
			
			otp();
			System.out.println(A.blue+"1: Reset password" + '\n' + "2: Recovery"+A.reset);
			
			while(true)
			{
				int m=sc.nextInt();
				if(m==1)
				{
					System.out.println(A.blink+A.purple+"Password must contain atleast 8 characters"+A.reset);
					System.out.println(A.green+"Enter your new password: "+A.reset);
					setPassword(sc.next());
					this.password=password;
					System.out.println(A.blue+"Your password changed Succesfully!"+A.reset);
					login(); 
					break;
				}
				else if(m==2)
				{
					System.out.println(A.green+"Your account details are: "+A.reset);
					System.out.println(A.yellow+"userName: "+ this.userName + '\n' +"password: "+ this.password+A.reset);
					login();
					break;
				}
				else
				{
					System.out.println("Invalid Option");
					System.out.println("Please enter valid option");
				}
			}		
		}
		else
		{
			System.out.println(A.red+"Registered mobile number mismatched"+A.reset);
			System.out.print(A.green+"Re-"+A.reset);
			forgot();
		}
			
	}



}


						//ROCK PAPER SCISSORS


class RockPaperScissor 
{
	//A game where the user competes against the computer.
	
	static void RPS() 
	{
	
		Scanner scn = new Scanner(System.in);
		
		while(true) 
		{
			System.out.println();
			System.out.println(A.blue+A.blink+"\t\t\t\t\t\t\t\t\t\t\tWelcome to the RockPaperScissors Game"+A.rstblink);
			System.out.println(); 
			System.out.println(); 
			
System.out.println(A.red+A.blink+"\t\t\t\t\t\t\t                                                              ....:;;;;;:....                       ");
System.out.println("\t\t\t\t\t\t\t                                                           ...;xXx+;::::+xXx;..                     ");
System.out.println("\t\t\t\t\t\t\t                                                         ..:xx+:::::::::::::+X+..                   ");
System.out.println("\t\t\t\t\t\t\t                                                        .:xx;:::::::::::::::::+X:.                  ");
System.out.println("\t\t\t\t\t\t\t                                                     ..:xx::::::;+xxxxxx+;:::::+x:.                 ");
System.out.println("\t\t\t\t\t\t\t                                                     .:X+:::::xX+........+X+::::x+.                 ");
System.out.println("\t\t\t\t\t\t\t                                                   ..+x:::::xx:............x;:::;X.                 ");
System.out.println("\t\t\t\t\t\t\t                                                  ..+X::::;X;.........;+...;x:::;X:.                ");
System.out.println("\t\t\t\t\t\t\t                                                 ..xx:::::xx....::..;+:....:x;::;X:.                ");
System.out.println("\t\t\t\t\t\t\t                                                 .+x::::::xx....;+x::.:::..:x;::;X.........         ");
System.out.println("\t\t\t\t\t\t\t                                                .;X:::::::xX;.......+;+.:;.++:::+XxxXXXX+..         ");
System.out.println("\t\t\t\t\t\t\t                          ............        ...X;::::::+x..;+;::...x;:.;X+:::::::;xX+...          ");
System.out.println("\t\t\t\t\t\t\t                 ........:;++xxXXxxX;..       ..xx::::::x+....:..:x::.;:..X;::::+xX+:...            ");
System.out.println("\t\t\t\t\t\t\t        ......::;+xXXXxx++;::::::::;x+..      .:x+:::::x+...;X+...x...;;.;X;::;X;..                 ");
System.out.println("\t\t\t\t\t\t\t        .+XXx+;;;::::::::::::::::::::+X:.     .;X:::::x;...+xx+...xx::xXX+::::x;..                  ");
System.out.println("\t\t\t\t\t\t\t       .:x;::::::::::::::::::::+x+::::;X;...  .;X::::x+...xx:x+..;X;++:::::::x+..                   ");
System.out.println("\t\t\t\t\t\t\t       .:X:::::;;::::::::::::+x:.X+:::::xx:.. .;X:::x;...x;::x+..;X:::::::::xx.                     ");
System.out.println("\t\t\t\t\t\t\t       .;x:::+x:+x:::::::::;X;..+x:::::::;X;. ..x+::+x;+X;:::X;..++::::::::x+..                     ");
System.out.println("\t\t\t\t\t\t\t       .x+:::+;..xx:::::::+x..:X+:::;xXXx::Xx:..+x::::::::::;X:.:X:::::::;X+..                      ");
System.out.println("\t\t\t\t\t\t\t      ..X;:::x;..xx:::::;X+..+X;:;xx;..:x;::+X;..xx::::::::::x+;X+::::::+x:..                       ");
System.out.println("\t\t\t\t\t\t\t      .:X;:::X:..+x::::xx...x+:+Xx...;Xx::::::Xx..+X;:::::::::::::::::+X+...                        ");
System.out.println("\t\t\t\t\t\t\t      .;x:::;x:...xx++x;..:xxxx;..:+X+:::::::::+X;.;xx;::::::::::::;xX;..                           ");
System.out.println("\t\t\t\t\t\t\t     ..xx:::+x.............+;...;Xx::::::+x;:::::Xx...XXX;:::::;xXXx...                             ");
System.out.println("\t\t\t\t\t\t\t     ..x+:::x+.......+.:+....:+x+:;+xXx+;:.xx::::x+......;;;+;;;:..............                     ");
System.out.println("\t\t\t\t\t\t\t     .:x;:::x;.......+...x...;XXX+.......xXX;:::xx..     .....:xXXXXXXXXXXXXX;....                  ");
System.out.println("\t\t\t\t\t\t\t     .;X:::;x:......:+....+:......:;+xx+;::::::+X..   ...;xXx+;::::::::::::::;xX;..                 ");
System.out.println("\t\t\t\t\t\t\t     .+x:::;X......:+.....:+...;Xx+:::::::::::;X......xXx;:::::::::;x;::::::::::X;.                 ");
System.out.println("\t\t\t\t\t\t\t     .x+::::x+....+:.......:;..;xxx++;:::::::;X;...+X+;:::::::::;+x:.:xx::::::::;X:.                ");
System.out.println("\t\t\t\t\t\t\t    ..x;:::::X;......................:;xxX;:;X+..;Xx::::::::::X+:+:....+X;::::::;X:                 ");
System.out.println("\t\t\t\t\t\t\t    ..:xx+::::x+............:++xx++++++;+x+:X;.:xx:::::::::;+X+...+;...x:xx::::+Xx;...              ");
System.out.println("\t\t\t\t\t\t\t     ....+Xx:::xx:.....::xxx+::::::::::::::X+..X+:::::::::xx..;;...;;:::x;xxx:::::+xX:...           ");
System.out.println("\t\t\t\t\t\t\t        ...:xx;::;+xXXx+;:::::::::::::::::xx..X+:::::::::;xx...:+..;+:......:x;::::::x+..           ");
System.out.println("\t\t\t\t\t\t\t           ..:xX+::::::::::::::::::::::::+x..;X;:::::::::X:.+:...++..........:x::::::;X:.           ");
System.out.println("\t\t\t\t\t\t\t             ..X+:::::::::::::::::::::::+X:..;x::::::::::X;..:+::+....;x:....:X:::::::x+..          ");
System.out.println("\t\t\t\t\t\t\t             .;X;::+X+;::::::::::::::;;+X:  .:X;::::::::::xx;...;x+:::;:.....;x:::::::x+..          ");
System.out.println("\t\t\t\t\t\t\t             .xx:+X;.:xXx;:::::;+xxXX+::..  ..+x:::::::::::;X;;+;.....;......x+::::::;X..           ");
System.out.println("\t\t\t\t\t\t\t             :X+X+......:+xXXx+;:.....      ...+X;::::::::::+X:.......;.....;x::::::+X;..           ");
System.out.println("\t\t\t\t\t\t\t           ..xXx...     .........             ...xXx+::::::::+x:......::...;X;:::::xX:.             ");
System.out.println("\t\t\t\t\t\t\t           ..+:.                                 ...;++xxxX:::;xx;.......;xx::::;xx:..              ");
System.out.println("\t\t\t\t\t\t\t             ..                                    ......+x::::::;xXx;;xX+:::::::xX;...             ");
System.out.println("\t\t\t\t\t\t\t                                                        .:X;:::::::::;;:::;+Xxx+;;;+X+:..           ");
System.out.println("\t\t\t\t\t\t\t                                                         .:Xx::::::::::+XXx:....:+xXXXX+.           ");
System.out.println("\t\t\t\t\t\t\t                                                          ..:+xXXxXXx++:...        .....         ");   
System.out.println("\t\t\t\t\t\t\t                                                           .............                      "+A.reset+A.rstblink);      
System.out.println();                                                                                

		//1. RANDOMIZED COMPUTER MOVE
		
			// array of string containing available moves.
			String [] availableMoves = {"Rock", "Paper", "Scissors"};
		
			// using Random() function on indices of array so that it chooses a random move.
			String computerMove = availableMoves[new Random().nextInt(availableMoves.length)];
		
			System.out.println(A.cyan+"Computer has chosen it's move."+A.reset);
			System.out.println();
			System.out.println("Now it's your turn to choose. Good Luck!");
			System.out.println();
		
		//2. PLAYER MOVE
		
			//input
			String userMove;
		
			// loop until the user chooses the correct move
			while(true) 
			{
				System.out.println(A.cyan+"Please choose your move from these available moves : 'Rock' 'Paper' 'Scissors' "+A.reset);
				System.out.println(A.green+"Enter the move you chose : "+A.reset);
				userMove = scn.nextLine();
			
				// checking if user's move is one of the available moves or not
				if(userMove.equals("Rock") || userMove.equals("ROCK") || userMove.equals("rock") || userMove.equals("paper") || userMove.equals("PAPER") || userMove.equals("Paper") || userMove.equals("scissors") || userMove.equals("SCISSORS") || userMove.equals("Scissors"))
				{
					System.out.println();
					break;
				}
			
				// if user didn't enter a valid input
				System.out.println();
				System.out.println(A.red+"Invalid Move!!");
				System.out.println(A.blue+"Please enter the move from the available moves only!"+A.reset);
				System.out.println();
			}
		
			//printing what computer chose
			System.out.println(A.green+"Computer chose : " +A.reset);
			System.out.println(computerMove);
		
		//3. COMPARING THE MOVES & DECIDING THE WINNER
		
			// checking for a tie
		
			if(userMove.equals(computerMove)) 
			{
				System.out.println();
				System.out.println(A.blue+"Its a tie!"+A.reset);
			}
		
			//checking for all other moves possible
		
			else if(userMove.equals("Rock") || userMove.equals("rock") || userMove.equals("ROCK") ) 
			{
			
				if(computerMove.equals("Paper")) 
				{
					System.out.println();
					System.out.println(A.blue+"Computer won!");
					System.out.println(A.blue+"Better luck next time!"+A.reset);
				} 
				else if(computerMove.equals("Scissors")) 
				{
					System.out.println();
					System.out.println(A.blue+"You won!");
					System.out.println("Congratulations!"+A.reset);
				}
			}
		
			else if(userMove.equals("Paper") || userMove.equals("PAPER") || userMove.equals("paper") ) 
			{
			
				if(computerMove.equals("Rock") || computerMove.equals("rock") || computerMove.equals("ROCK")) 
				{
					System.out.println();
					System.out.println(A.blue+"You won!");
					System.out.println("Congratulations!"+A.reset);
				} 
				else if(computerMove.equals("Scissors") || computerMove.equals("scissors") || computerMove.equals("SCISSORS")) 
				{
					System.out.println();
					System.out.println(A.blue+"Computer won!");
					System.out.println("Better luck next time!"+A.reset);
				}
			}
		
			else if(userMove.equals("Scissors") || userMove.equals("scissors") || userMove.equals("SCISSORS")  ) 
			{
			
				if(computerMove.equals("Paper")) 
				{
					System.out.println();
					System.out.println(A.blue+"You won!");
					System.out.println("Congratulations!"+A.reset);
				} 
				else if(computerMove.equals("Rock")) 
				{
					System.out.println();
					System.out.println(A.blue+"Computer won!");
					System.out.println("Better luck next time!"+A.reset);
				}
			}
			
			System.out.println();
			String playAgain;
			System.out.println(A.yellow+"Do you want to play again? "+A.reset);
			
			// loop until the user chooses the correct option
			while(true) 
			{
				
				System.out.println(A.cyan+"Type 'yes' or 'no' "+A.reset);
				playAgain = scn.nextLine();
				
				if(playAgain.equals("yes") || playAgain.equals("YES")|| playAgain.equals("Yes") || playAgain.equals("no") || playAgain.equals("NO") || playAgain.equals("No")) 
				{
					System.out.println();
					System.out.println(A.blink+"\t\t\t\t\t\t\t\t\t*****************************************************************************"+A.reset);
					System.out.println();
					break;
				}
				System.out.println();
				System.out.println(A.red+"Invalid Input"+A.reset);
				System.out.println();
			}
			
			if(playAgain.equals("no") || playAgain.equals("No") || playAgain.equals("NO")) 
			{
				break;
			}
		}
	}
}



						// Guessing game
 

class GuessingGame 
{
     	static Scanner sc1=new Scanner(System.in);
       void GG()
       {
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();

System.out.println(A.yellow+A.blink+"\t\t\t\t ## ##   ##  ###  ### ###   ## ##    ## ##     ####   ###  ##   ## ##             ## ##     ##     ##   ##  ### ###  ");
System.out.println("\t\t\t\t##   ##  ##   ##   ##  ##  ##   ##  ##   ##     ##      ## ##  ##   ##           ##   ##     ##     ## ##    ##  ##  ");
System.out.println("\t\t\t\t##       ##   ##   ##      ####     ####        ##     # ## #  ##                ##        ## ##   # ### #   ##      ");
System.out.println("\t\t\t\t##  ###  ##   ##   ## ##    #####    #####      ##     ## ##   ##  ###           ##  ###   ##  ##  ## # ##   ## ##   ");
System.out.println("\t\t\t\t##   ##  ##   ##   ##          ###      ###     ##     ##  ##  ##   ##           ##   ##   ## ###  ##   ##   ##      ");
System.out.println("\t\t\t\t##   ##  ##   ##   ##  ##  ##   ##  ##   ##     ##     ##  ##  ##   ##           ##   ##   ##  ##  ##   ##   ##  ##  ");
System.out.println("\t\t\t\t ## ##    ## ##   ### ###   ## ##    ## ##     ####   ###  ##   ## ##             ## ##   ###  ##  ##   ##  ### ###  "+A.reset);
                                                                                                                     
		System.out.println();
		System.out.println();
		System.out.println();


           System.out.println(A.purple+"Let's play a Guessing game.  Computer will pick a number between 1 and 100, and you try to guess it.");
	   System.out.println();
	   System.out.println("Computer has already chosen a number. Guess it if you can..."+A.reset);
	   while(true)
	   {
		playGame();
		System.out.println(A.purple+"Would you like to play again? Y/N "+A.reset);
		String playAgain=sc1.next();
		if(playAgain.equals("Y") || playAgain.equals("y"))
		{
			System.out.println();
			GG();
			break;
		}
		else if(playAgain.equals("n") || playAgain.equals("N"))
		{
			System.out.println();
			break;
		}
	   }
          System.out.println(A.blink+A.blue+"\t\t\t\t\t\t\t\t\t\t\tThanks for playing.Goodbye....."+A.reset);
        }         
        
        static void playGame() 
	{
            int computersNumber; 
            int usersGuess;      
            int guessCount;      
            computersNumber = (int)(100 * Math.random()) + 1;
            guessCount = 0;
            System.out.println();
            System.out.println("What is your first guess?");
            Scanner sc= new Scanner(System.in);   
            while (true) 
	    {
               usersGuess = sc.nextInt();  
               guessCount++;
               if (usersGuess == computersNumber) 
	       {
		  System.out.println();
                  System.out.println(A.cyan+A.blink+"You got it in " + guessCount
                          + " guesses!  Computer number was " + computersNumber+A.reset);
                  break;  
               }
               if (guessCount == 6) 
	       {
		  System.out.println();
                  System.out.println(A.green+"You didn't get the number in 6 guesses.");
                  System.out.println("You lose.  Computer number was " + computersNumber+A.reset);
                  break;  
               }
               if (usersGuess < computersNumber)
	       {
                  System.out.println(A.red+"That's too low.  Try again:"+A.reset);	
		  System.out.println();
	       }
		  
               else if (usersGuess > computersNumber)
	       {
                  System.out.println(A.blue+"That's too high.  Try again:"+A.reset);
		  System.out.println();
	       }
            }
            System.out.println();
        } 
                    
}





	
class USER extends A
{
	
	static Scanner sc=new Scanner(System.in);
	public static void main(String[]args)
	{
		System.out.println();
		System.out.println("WHICH APP DO YOU WANT TO OPEN");
		System.out.println();
		System.out.println(cyan+"Press \n'S' or 's'for Swiggy, 'z' or 'Z' for Zomato, 'Rock' or 'ROCK' or 'rock' for RockPaperScissors, 'G' or 'g' for GUESSING GAME"+reset); 
		String ch=sc.next();
		if(ch.equals("z") || ch.equals("Z"))
		{
			System.out.println();
			Zomato a=new Zomato();
			a.signup();
		}
		else if(ch.equals("s") || ch.equals("S"))
		{
			System.out.println();
			Swiggy b=new Swiggy();
			b.signup();
		}
		else if(ch.equals("Rock") || ch.equals("rock") || ch.equals("ROCK"))
		{
			System.out.println();
			RockPaperScissor.RPS();
		}
		else if(ch.equals("g") || ch.equals("G"))
		{
			System.out.println();
			GuessingGame c=new GuessingGame();
			c.GG();
		} 
		else
		{
			System.out.println();
			System.out.println(red+"Invalid Input!!"+reset);
		}
	}
}
		
	











