import java.util.Scanner; 
class first_project {
    
    static Scanner scan = new Scanner(System.in);
    public static void main(String []args) throws Exception {
        System.out.println("\t\t\t\t====!WELCOME TO SWIGGY!====");
        
        System.out.println();
        System.out.println("\t\t\t\t\t  SIGNUP");
        
        System.out.print("  Enter Your Phone Number :");
        Long phone = scan.nextLong();
        scan.nextLine();
        System.out.print("  Enter Your Own Password :");
        String pass = scan.nextLine();
            
        System.out.println();
        
        System.out.println("\t\t\t\t    OTP Generating....");
        Thread.sleep(3000);
        
        int otp_generate =(int)(Math.random()*9000+1000); 
        System.out.println("  OTP Generated :"+otp_generate);
        
        System.out.print("\t\t\t\t     Enter Your Otp :");
        int enter_otp = scan.nextInt();
        
        if (enter_otp==otp_generate) {
			System.out.println("");
            System.out.println("\t\t\t\tRedirect To Login Page......");
			System.out.println("");
			System.out.println("\t\t\t\t---------------------------");
            Thread.sleep(3000);
            
            System.out.println("\t\t\t\t\t...LOGIN...");
            System.out.println("");
            System.out.print("Enter Your Registered Mobile Number :");
            Long reg_phone = scan.nextLong();
            
            if (reg_phone.equals(phone)) {
                scan.nextLine();
                System.out.print("\t\tEnter Your Password :");
                String reg_pass = scan.nextLine();
                
                if (reg_pass.equals(pass)) {
                    
                    System.out.println("\t\t\t\t*_|.......Login Successfull......|_*");
                    Thread.sleep(3000);
					System.out.println("\t\t\t---------------------------------------------------");
                    System.out.println("\t\t\t***************==WELCOME TO SWIGGY==***************");
                    System.out.println("\t\t\t\t     ==>Choose The Hotel");
                    System.out.println("\t\t\t\t    ------------------------");
                    
                    System.out.println("\t\t\t\t\t   1.curry cloud\n\t\t\t\t\t   2.Vada valli\n\t\t\t\t\t   3.Dosa Dreem");
                    
                    System.out.print("\t\t\t\t\t  Enter The Hotel Number: ");
                    int hotel = scan.nextInt();
                    
                    switch (hotel) {
						//case 1 (Hotel)
                        case 1 -> {
                            System.out.println("\t\t\t\t\t  Welcome To Curry Cloud");
                            System.out.println("\t\t\t\t\t   -->Choose:\n\t\t\t\t\t      1.VEG \n\t\t\t\t\t      2.NON-VEG");
                            
                            System.out.print("\t\t\t\t\t  Enter The Number: ");
                            int veg_nonveg = scan.nextInt();
                            
                            switch (veg_nonveg) {
                                case 1 -> {
                                    System.out.println("\t\t\t\t    VEG MENU LIST");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| MENU           =      PRICE  |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| 1.CHAPATI      =      Rs 45  |");
                                    System.out.println("\t\t\t\t| 2.IDLY         =      Rs 50  |");
                                    System.out.println("\t\t\t\t| 3.DOSA         =      Rs 50  |");
                                    System.out.println("\t\t\t\t| 4.POORI        =      Rs 45  |");
                                    System.out.println("\t\t\t\t| 5.PONGAL       =      Rs 60  |");
                                    System.out.println("\t\t\t\t| 6.VEG RICE     =      Rs 70  |");
                                    System.out.println("\t\t\t\t| 7.VEG BIRYANI  =      Rs 100 |");
                                    System.out.println("\t\t\t\t| 8.VEG BURGER   =      Rs 150 |");
                                    System.out.println("\t\t\t\t| 9.VEG SANDWICH =      Rs 120 |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    
                                    System.out.print("Choose The Menu: ");
                                    int food = scan.nextInt();
                                    
                                    switch (food) {
                                        case 1 -> {
                                            System.out.println("\t\t\t\tCHAPATI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 45;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("  1.PHONE PAY\n  2.GOOGLE PAY\n  3.PAYTM");
                                            
                                            System.out.print("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("\t\t\t\tPHONE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
												}
													case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
                                                }
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }// case 1 food
										case 2 -> {
                                            System.out.println("\t\t\t\tIDLY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int idly = 50;
                                            
                                            int total = (qt*idly);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :IDLY     |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 2 food
										case 3 -> {
                                            System.out.println("\t\t\t\tDOSA");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int dosa = 50;
                                            
                                            int total = (qt*dosa);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :DOSA     |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 3 food
										case 4 -> {
                                            System.out.println("\t\t\t\tPOORI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int pori = 45;
                                            
                                            int total = (qt*pori);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :POORI     |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 4 food
										case 5 -> {
                                            System.out.println("\t\t\t\tPONGAL");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int pongal = 60;
                                            
                                            int total = (qt*pongal);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :PONGAL    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }// case 5 food
										case 6 -> {
                                            System.out.println("\t\t\t\tVEG RICE");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int vegrice = 70;
                                            
                                            int total = (qt*vegrice);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :VEG RICE  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 6 food
										case 7 -> {
                                            System.out.println("\t\t\t\tVEG BIRYANI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int vegbriyani = 45;
                                            
                                            int total = (qt*vegbriyani);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD    :VEG BIRYANI|");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 7 food
										case 8 -> {
                                            System.out.println("\t\t\t\tVEG BURGER");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int vegburger = 45;
                                            
                                            int total = (qt*vegburger);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :VEG BURGER|");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        } //case 8 food
										case 9 -> {
                                            System.out.println("\t\t\t\tSANDWICH");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int sandwich = 45;
                                            
                                            int total = (qt*sandwich);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :SANDWICH  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }// case 9 food
										
										default -> {
                                                    System.out.println("\t\t\t\tInvalid Item!!!!");
                                                }
                                    } // end switch(food)
                                }// case 1 veg_nonveg
								case 2 -> {
                                    System.out.println("\t\t\t\t    NON-VEG MENU LIST");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| MENU           =      PRICE  |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| 1.CHICKEN 65   =     Rs 150  |");
                                    System.out.println("\t\t\t\t| 2.MUTTON       =     Rs 250  |");
                                    System.out.println("\t\t\t\t| 3.KADAI        =     Rs 120  |");
                                    System.out.println("\t\t\t\t| 4.CHICKEN ROLL =     Rs 170  |");
                                    System.out.println("\t\t\t\t| 5.MUTTON ROLL  =     Rs 150  |");
                                    System.out.println("\t\t\t\t| 6.FISH FRY     =     Rs 200  |");
                                    System.out.println("\t\t\t\t| 7.EGG FRY      =     Rs 100  |");
                                    System.out.println("\t\t\t\t| 8.CHICKEN FRY  =     Rs 150  |");
                                    System.out.println("\t\t\t\t| 9.MUTTON FRY   =     Rs 180  |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    
                                    System.out.print("Choose The Menu: ");
                                    int food = scan.nextInt();
                                    
                                    switch (food) {
                                        case 1 -> {
                                            System.out.println("\t\t\t\tCHICKEN 65");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 150;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN 65  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN 65  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN 65  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 1 food
										
										case 2 -> {
                                            System.out.println("\t\t\t\tMUTTON ");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 250;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON   |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                         System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON   |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                         System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON   |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        } //case 2 food
										
										case 3 -> {
                                            System.out.println("\t\t\t\tKADAI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 120;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : KADAI    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : KADAI    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : KADAI    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }//case3 food
										case 4 -> {
                                            System.out.println("\t\t\t\tCHICKEN ROLL");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 170;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     :CHICKEN ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     :CHICKEN ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     :CHICKEN ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 4 food
										
										case 5 -> {
                                            System.out.println("\t\t\t\tMUTTON ROLL");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 150;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 5 food
										
										case 6 -> {
                                            System.out.println("\t\t\t\tFISH FRY ");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 200;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : FISH FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : FISH FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : FISH FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 6 food
										
										case 7 -> {
                                            System.out.println("\t\t\t\tEGG FRY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 100;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : EGG FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : EGG FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : EGG FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 7 food
										
										case 8 -> {
                                            System.out.println("\t\t\t\tCHICKEN FRY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 150;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 8 food
										
										case 9 -> {
                                            System.out.println("\t\t\t\tMUTTON FRY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 180;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }//case 9 food
										
										default -> {
                                              System.out.println("\t\t\t\tInvalid Item!!!!");
								}
                                    } // end switch(food)
                                }// case 2 veg_nonveg
								default -> {
                                              System.out.println("\t\t\t\tInvalid!!!!");
								}
                            } //  end switch(veg_nonveg)
							
                        }
                        
						//case 2 (hotel)
						case 2 -> {
                            System.out.println("\t\t\t\t\t  Welcome To Vada valli");
                            System.out.println("\t\t\t\t\t   -->Choose:\n\t\t\t\t\t      1.VEG \n\t\t\t\t\t      2.NON-VEG");
                            
                            System.out.print("\t\t\t\t\t  Enter The Number: ");
                            int veg_nonveg = scan.nextInt();
                            
                            switch (veg_nonveg) {
                                case 1 -> {
                                    System.out.println("\t\t\t\t    VEG MENU LIST");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| MENU           =      PRICE  |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| 1.CHAPATI      =      Rs 45  |");
                                    System.out.println("\t\t\t\t| 2.IDLY         =      Rs 50  |");
                                    System.out.println("\t\t\t\t| 3.DOSA         =      Rs 50  |");
                                    System.out.println("\t\t\t\t| 4.POORI        =      Rs 45  |");
                                    System.out.println("\t\t\t\t| 5.PONGAL       =      Rs 60  |");
                                    System.out.println("\t\t\t\t| 6.VEG RICE     =      Rs 70  |");
                                    System.out.println("\t\t\t\t| 7.VEG BIRYANI  =      Rs 100 |");
                                    System.out.println("\t\t\t\t| 8.VEG BURGER   =      Rs 150 |");
                                    System.out.println("\t\t\t\t| 9.VEG SANDWICH =      Rs 120 |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    
                                    System.out.print("Choose The Menu: ");
                                    int food = scan.nextInt();
                                    
                                    switch (food) {
                                        case 1 -> {
                                            System.out.println("\t\t\t\tCHAPATI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 45;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("  1.PHONE PAY\n  2.GOOGLE PAY\n  3.PAYTM");
                                            
                                            System.out.print("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("\t\t\t\tPHONE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
												}
													case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
                                                }
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }// case 1 food
										case 2 -> {
                                            System.out.println("\t\t\t\tIDLY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int idly = 50;
                                            
                                            int total = (qt*idly);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :IDLY     |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 2 food
										case 3 -> {
                                            System.out.println("\t\t\t\tDOSA");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int dosa = 50;
                                            
                                            int total = (qt*dosa);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :DOSA     |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 3 food
										case 4 -> {
                                            System.out.println("\t\t\t\tPOORI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int pori = 45;
                                            
                                            int total = (qt*pori);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :POORI     |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 4 food
										case 5 -> {
                                            System.out.println("\t\t\t\tPONGAL");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int pongal = 60;
                                            
                                            int total = (qt*pongal);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :PONGAL    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }// case 5 food
										case 6 -> {
                                            System.out.println("\t\t\t\tVEG RICE");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int vegrice = 70;
                                            
                                            int total = (qt*vegrice);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :VEG RICE  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 6 food
										case 7 -> {
                                            System.out.println("\t\t\t\tVEG BIRYANI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int vegbriyani = 45;
                                            
                                            int total = (qt*vegbriyani);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD    :VEG BIRYANI|");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 7 food
										case 8 -> {
                                            System.out.println("\t\t\t\tVEG BURGER");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int vegburger = 45;
                                            
                                            int total = (qt*vegburger);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :VEG BURGER|");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        } //case 8 food
										case 9 -> {
                                            System.out.println("\t\t\t\tSANDWICH");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int sandwich = 45;
                                            
                                            int total = (qt*sandwich);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :SANDWICH  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }// case 9 food
										
										default -> {
                                                    System.out.println("\t\t\t\tInvalid Item!!!!");
                                                }
                                    } // end switch(food)
                                }// case 1 veg_nonveg
								case 2 -> {
                                    System.out.println("\t\t\t\t    NON-VEG MENU LIST");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| MENU           =      PRICE  |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| 1.CHICKEN 65   =     Rs 150  |");
                                    System.out.println("\t\t\t\t| 2.MUTTON       =     Rs 250  |");
                                    System.out.println("\t\t\t\t| 3.KADAI        =     Rs 120  |");
                                    System.out.println("\t\t\t\t| 4.CHICKEN ROLL =     Rs 170  |");
                                    System.out.println("\t\t\t\t| 5.MUTTON ROLL  =     Rs 150  |");
                                    System.out.println("\t\t\t\t| 6.FISH FRY     =     Rs 200  |");
                                    System.out.println("\t\t\t\t| 7.EGG FRY      =     Rs 100  |");
                                    System.out.println("\t\t\t\t| 8.CHICKEN FRY  =     Rs 150  |");
                                    System.out.println("\t\t\t\t| 9.MUTTON FRY   =     Rs 180  |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    
                                    System.out.print("Choose The Menu: ");
                                    int food = scan.nextInt();
                                    
                                    switch (food) {
                                        case 1 -> {
                                            System.out.println("\t\t\t\tCHICKEN 65");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 150;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN 65  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN 65  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN 65  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 1 food
										
										case 2 -> {
                                            System.out.println("\t\t\t\tMUTTON ");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 250;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON   |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                         System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON   |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                         System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON   |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        } //case 2 food
										
										case 3 -> {
                                            System.out.println("\t\t\t\tKADAI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 120;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : KADAI    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : KADAI    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : KADAI    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }//case3 food
										case 4 -> {
                                            System.out.println("\t\t\t\tCHICKEN ROLL");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 170;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     :CHICKEN ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     :CHICKEN ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     :CHICKEN ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 4 food
										
										case 5 -> {
                                            System.out.println("\t\t\t\tMUTTON ROLL");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 150;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 5 food
										
										case 6 -> {
                                            System.out.println("\t\t\t\tFISH FRY ");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 200;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : FISH FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : FISH FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : FISH FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 6 food
										
										case 7 -> {
                                            System.out.println("\t\t\t\tEGG FRY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 100;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : EGG FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : EGG FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : EGG FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 7 food
										
										case 8 -> {
                                            System.out.println("\t\t\t\tCHICKEN FRY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 150;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 8 food
										
										case 9 -> {
                                            System.out.println("\t\t\t\tMUTTON FRY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 180;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }//case 9 food
										
										default -> {
                                              System.out.println("\t\t\t\tInvalid Item!!!!");
								}
                                    } // end switch(food)
                                }// case 2 veg_nonveg
								default -> {
                                              System.out.println("\t\t\t\tInvalid!!!!");
								}
                            } //  end switch(veg_nonveg)
							
                        }
						//case 3 (Hotel)
						case 3 -> {
                            System.out.println("\t\t\t\t\t  Welcome To Dosa Dreem");
                            System.out.println("\t\t\t\t\t   -->Choose:\n\t\t\t\t\t      1.VEG \n\t\t\t\t\t      2.NON-VEG");
                            
                            System.out.print("\t\t\t\t\t  Enter The Number: ");
                            int veg_nonveg = scan.nextInt();
                            
                            switch (veg_nonveg) {
                                case 1 -> {
                                    System.out.println("\t\t\t\t    VEG MENU LIST");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| MENU           =      PRICE  |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| 1.CHAPATI      =      Rs 45  |");
                                    System.out.println("\t\t\t\t| 2.IDLY         =      Rs 50  |");
                                    System.out.println("\t\t\t\t| 3.DOSA         =      Rs 50  |");
                                    System.out.println("\t\t\t\t| 4.POORI        =      Rs 45  |");
                                    System.out.println("\t\t\t\t| 5.PONGAL       =      Rs 60  |");
                                    System.out.println("\t\t\t\t| 6.VEG RICE     =      Rs 70  |");
                                    System.out.println("\t\t\t\t| 7.VEG BIRYANI  =      Rs 100 |");
                                    System.out.println("\t\t\t\t| 8.VEG BURGER   =      Rs 150 |");
                                    System.out.println("\t\t\t\t| 9.VEG SANDWICH =      Rs 120 |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    
                                    System.out.print("Choose The Menu: ");
                                    int food = scan.nextInt();
                                    
                                    switch (food) {
                                        case 1 -> {
                                            System.out.println("\t\t\t\tCHAPATI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 45;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("  1.PHONE PAY\n  2.GOOGLE PAY\n  3.PAYTM");
                                            
                                            System.out.print("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("\t\t\t\tPHONE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
												}
													case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
                                                }
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }// case 1 food
										case 2 -> {
                                            System.out.println("\t\t\t\tIDLY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int idly = 50;
                                            
                                            int total = (qt*idly);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :IDLY     |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 2 food
										case 3 -> {
                                            System.out.println("\t\t\t\tDOSA");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int dosa = 50;
                                            
                                            int total = (qt*dosa);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :DOSA     |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 3 food
										case 4 -> {
                                            System.out.println("\t\t\t\tPOORI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int pori = 45;
                                            
                                            int total = (qt*pori);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :POORI     |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 4 food
										case 5 -> {
                                            System.out.println("\t\t\t\tPONGAL");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int pongal = 60;
                                            
                                            int total = (qt*pongal);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :PONGAL    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }// case 5 food
										case 6 -> {
                                            System.out.println("\t\t\t\tVEG RICE");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int vegrice = 70;
                                            
                                            int total = (qt*vegrice);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :VEG RICE  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 6 food
										case 7 -> {
                                            System.out.println("\t\t\t\tVEG BIRYANI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int vegbriyani = 45;
                                            
                                            int total = (qt*vegbriyani);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD    :VEG BIRYANI|");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }//case 7 food
										case 8 -> {
                                            System.out.println("\t\t\t\tVEG BURGER");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int vegburger = 45;
                                            
                                            int total = (qt*vegburger);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :VEG BURGER|");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        } //case 8 food
										case 9 -> {
                                            System.out.println("\t\t\t\tSANDWICH");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int sandwich = 45;
                                            
                                            int total = (qt*sandwich);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     :SANDWICH  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													else{
														System.out.println("Invalid Amount!!!!");
													}
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHAPATI  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
											
                                        }// case 9 food
										
										default -> {
                                                    System.out.println("\t\t\t\tInvalid Item!!!!");
                                                }
                                    } // end switch(food)
                                }// case 1 veg_nonveg
								case 2 -> {
                                    System.out.println("\t\t\t\t    NON-VEG MENU LIST");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| MENU           =      PRICE  |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    System.out.println("\t\t\t\t| 1.CHICKEN 65   =     Rs 150  |");
                                    System.out.println("\t\t\t\t| 2.MUTTON       =     Rs 250  |");
                                    System.out.println("\t\t\t\t| 3.KADAI        =     Rs 120  |");
                                    System.out.println("\t\t\t\t| 4.CHICKEN ROLL =     Rs 170  |");
                                    System.out.println("\t\t\t\t| 5.MUTTON ROLL  =     Rs 150  |");
                                    System.out.println("\t\t\t\t| 6.FISH FRY     =     Rs 200  |");
                                    System.out.println("\t\t\t\t| 7.EGG FRY      =     Rs 100  |");
                                    System.out.println("\t\t\t\t| 8.CHICKEN FRY  =     Rs 150  |");
                                    System.out.println("\t\t\t\t| 9.MUTTON FRY   =     Rs 180  |");
                                    System.out.println("\t\t\t\t--------------------------------");
                                    
                                    System.out.print("Choose The Menu: ");
                                    int food = scan.nextInt();
                                    
                                    switch (food) {
                                        case 1 -> {
                                            System.out.println("\t\t\t\tCHICKEN 65");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 150;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN 65  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN 65  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN 65  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 1 food
										
										case 2 -> {
                                            System.out.println("\t\t\t\tMUTTON ");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 250;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON   |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                         System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON   |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                         System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON   |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        } //case 2 food
										
										case 3 -> {
                                            System.out.println("\t\t\t\tKADAI");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 120;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : KADAI    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : KADAI    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : KADAI    |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }//case3 food
										case 4 -> {
                                            System.out.println("\t\t\t\tCHICKEN ROLL");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 170;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     :CHICKEN ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     :CHICKEN ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     :CHICKEN ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 4 food
										
										case 5 -> {
                                            System.out.println("\t\t\t\tMUTTON ROLL");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 150;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t---------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER              |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON ROLL  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"        |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"     |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 5 food
										
										case 6 -> {
                                            System.out.println("\t\t\t\tFISH FRY ");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 200;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : FISH FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : FISH FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : FISH FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 6 food
										
										case 7 -> {
                                            System.out.println("\t\t\t\tEGG FRY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 100;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : EGG FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : EGG FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t-----------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER          |");
                                                        System.out.println("\t\t\t\t| FOOD     : EGG FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"    |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+" |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 7 food
										
										case 8 -> {
                                            System.out.println("\t\t\t\tCHICKEN FRY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 150;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : CHICKEN FRY |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }// case 8 food
										
										case 9 -> {
                                            System.out.println("\t\t\t\tMUTTON FRY");
                                            System.out.print("\t\t\t\tQUANTITY:");
                                            int qt = scan.nextInt();
                                            
                                            Thread.sleep(2000);
                                            int chapati = 180;
                                            
                                            int total = (qt*chapati);
                                            System.out.println("\t\t\t\tTotal Amount = "+total);
                                            
                                            Thread.sleep(2000);
                                            System.out.println("\t\t\t\tPAYMENT METHODS");
                                            System.out.println("1.PHONE PAY\n2.GOOGLE PAY\n3.PAYTM");
                                            
                                            System.out.println("\t\t\t\tCHOOSE ANY PAY :");
                                            int pay = scan.nextInt();
                                            
                                            switch (pay) {
                                                case 1 -> {
                                                    System.out.println("PHONE PAY");
                                                    System.out.println("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													
                                                }
												case 2 -> {
                                                    System.out.println("\t\t\t\tGOOGLE PAY");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
													case 3 -> {
                                                    System.out.println("\t\t\t\t PAYTM");
                                                    System.out.print("\t\t\t\tEnter Your Amount:");
                                                    double amount = scan.nextDouble();
                                                    System.out.println("\t\t\t\tProcessing.....");
                                                    Thread.sleep(2000);
                                                    if (amount==total) {
                                                        System.out.println("\t\t\t\t--------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER             |");
                                                        System.out.println("\t\t\t\t| FOOD     : MUTTON FRY  |");
                                                        System.out.println("\t\t\t\t| QUANTITY :"+qt+"       |");
                                                        System.out.println("\t\t\t\t| TOTAL    :"+total+"    |");
                                                        Thread.sleep(2000);
                                                        System.out.println("\t\t\t\t------------------------------");
                                                        System.out.println("\t\t\t\t| YOUR ORDER CONFIRMED (-_-) |");
                                                        System.out.println("\t\t\t\t------------------------------");
                                                    }
													}
                                                default -> {
                                                    System.out.println("\t\t\t\tInvalid Payment Method!!!!");
                                                }
                                            } // end switch(pay)
                                        }//case 9 food
										
										default -> {
                                              System.out.println("\t\t\t\tInvalid Item!!!!");
								}
                                    } // end switch(food)
                                }// case 2 veg_nonveg
								default -> {
                                              System.out.println("\t\t\t\tInvalid!!!!");
								}
                            } //  end switch(veg_nonveg)
							
                        }
                        
                       default -> {
                            System.out.println("\t\t\t\tInvalid Hotel !!!");
                        } 
                    } //  end switch(hotel)
					
                    
                } else {
                    System.out.println("\t\t\tWrong password!!!");    
                }
            } else {
                System.out.println("\t\t\tinvalid Mobile Number!!!");
            }
        } else {
            System.out.println("\t\t\tInvalid Otp!!!");
        }
    }
}
