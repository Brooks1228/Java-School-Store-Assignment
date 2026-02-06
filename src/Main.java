import java.util.Scanner;

public class Main {

    public static int findindexininventory(String[] itemnames, String searchname) {
        for (int i = 0; i < itemnames.length; i++) {
            if (itemnames[i].equalsIgnoreCase(searchname)) {
                return i;
            }
        }
        return -1;
    }

    public static int findcartindex(String[] cartitems, String itemname, int cartcount) {
        for (int i = 0; i < cartcount; i++) {
            if (cartitems[i].equalsIgnoreCase(itemname)) {
                return i;
            }
        }
        return -1;
    }

    public static void displayitem(String name, double price) {
        System.out.printf("item: %s | price: $%.2f%n", name, price);
    }

    public static void displayitem(String name, double price, int stock) {
        System.out.printf("item: %s | price: $%.2f | stock: %d%n", name, price, stock);
    }

    public static void printcatagories(String[][] categories) {
        System.out.println("\n=== store catagories ===");
        for (int i = 0; i < categories.length; i++) {
            System.out.print(categories[i][0] + ": ");
            for (int j = 1; j < categories[i].length; j++) {
                System.out.print(categories[i][j]);
                if (j < categories[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void printinventory(String[] itemnames, double[] itemprices, int[] itemstock) {
        System.out.println("=== all items ===");
        for (int i = 0; i < itemnames.length; i++) {
            displayitem(itemnames[i], itemprices[i], itemstock[i]);
        }
        System.out.println();
    }

    public static double sum(double... vals) {
        double total = 0;
        for (double v : vals) {
            total += v;
        }
        return total;
    }

    public static void displaycart(String[] cartitems, int[] cartqty, int cartcount,
                                   String[] itemnames, double[] itemprices) {
        if (cartcount == 0) {
            System.out.println("\nyour cart is emty.\n");
            return;
        }

        System.out.println("\n=== your cart ===");
        for (int i = 0; i < cartcount; i++) {
            int idx = findindexininventory(itemnames, cartitems[i]);
            if (idx != -1) {
                double linetotal = itemprices[idx] * cartqty[i];
                System.out.printf("%s x%d @ $%.2f = $%.2f%n",
                        cartitems[i], cartqty[i], itemprices[idx], linetotal);
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String[] itemnames = new String[12];
        itemnames[0] = "chips";
        itemnames[1] = "granola bar";
        itemnames[2] = "cookies";
        itemnames[3] = "candy";
        itemnames[4] = "water";
        itemnames[5] = "soda";
        itemnames[6] = "juice";
        itemnames[7] = "energy drink";
        itemnames[8] = "pencil";
        itemnames[9] = "notebook";
        itemnames[10] = "eraser";
        itemnames[11] = "highliter";

        double[] itemprices = new double[12];
        itemprices[0] = 1.50;
        itemprices[1] = 2.00;
        itemprices[2] = 1.75;
        itemprices[3] = 0.75;
        itemprices[4] = 1.00;
        itemprices[5] = 1.50;
        itemprices[6] = 2.00;
        itemprices[7] = 3.00;
        itemprices[8] = 0.50;
        itemprices[9] = 3.50;
        itemprices[10] = 0.25;
        itemprices[11] = 2.50;

        int[] itemstock = new int[12];
        itemstock[0] = 20;
        itemstock[1] = 15;
        itemstock[2] = 18;
        itemstock[3] = 25;
        itemstock[4] = 30;
        itemstock[5] = 20;
        itemstock[6] = 15;
        itemstock[7] = 10;
        itemstock[8] = 50;
        itemstock[9] = 20;
        itemstock[10] = 40;
        itemstock[11] = 15;

        String[][] catagories = new String[3][];
        catagories[0] = new String[5];
        catagories[0][0] = "snacks";
        catagories[0][1] = "chips";
        catagories[0][2] = "granola bar";
        catagories[0][3] = "cookies";
        catagories[0][4] = "candy";

        catagories[1] = new String[5];
        catagories[1][0] = "drinks";
        catagories[1][1] = "water";
        catagories[1][2] = "soda";
        catagories[1][3] = "juice";
        catagories[1][4] = "energy drink";

        catagories[2] = new String[5];
        catagories[2][0] = "supplys";
        catagories[2][1] = "pencil";
        catagories[2][2] = "notebook";
        catagories[2][3] = "eraser";
        catagories[2][4] = "highliter";

        String[] cartitems = new String[20];
        int[] cartqty = new int[20];
        int cartcount = 0;

        boolean isrunning = true;

        while (isrunning == true) {
            System.out.println("╔═══════════════════════════════╗");
            System.out.println("║   school store - main menu    ║");
            System.out.println("╚═══════════════════════════════╝");
            System.out.println("1. view catagories and items");
            System.out.println("2. search for an item");
            System.out.println("3. add item to cart");
            System.out.println("4. view cart");
            System.out.println("5. checkout");
            System.out.println("6. quit");
            System.out.print("enter your choice (1-6): ");

            int choice = 0;
            choice = scan.nextInt();
            scan.nextLine();

            if (choice < 1 || choice > 6) {
                System.out.println("\ninvalid choice! please enter 1-6.\n");
                continue;
            }

            if (choice == 1) {
                printcatagories(catagories);
                printinventory(itemnames, itemprices, itemstock);
            }

            if (choice == 2) {
                System.out.print("\nenter item name to serch: ");
                String searchname = scan.nextLine();
                int searchindex = findindexininventory(itemnames, searchname);

                if (searchindex == -1) {
                    System.out.println("item not found in inventory.\n");
                } else {
                    System.out.println("\nitem found!");
                    displayitem(itemnames[searchindex], itemprices[searchindex],
                            itemstock[searchindex]);
                    System.out.println();
                }
            }

            if (choice == 3) {
                System.out.print("\nenter item name to add: ");
                String additemname = scan.nextLine();
                int addindex = findindexininventory(itemnames, additemname);

                if (addindex == -1) {
                    System.out.println("item not found in inventory.\n");
                } else {
                    System.out.print("enter quantitty: ");
                    int qty = scan.nextInt();
                    scan.nextLine();

                    if (qty <= 0) {
                        System.out.println("invalid quantity! must be greater than 0.\n");
                    } else {
                        if (qty > itemstock[addindex]) {
                            System.out.println("not enough stock! only " + itemstock[addindex] + " available.\n");
                        } else {
                            int cartindex = findcartindex(cartitems, additemname, cartcount);

                            if (cartindex != -1) {
                                cartqty[cartindex] = cartqty[cartindex] + qty;
                                System.out.println("updated " + additemname + " quantity to " + cartqty[cartindex] + " in cart.\n");
                            } else {
                                cartitems[cartcount] = itemnames[addindex];
                                cartqty[cartcount] = qty;
                                cartcount = cartcount + 1;
                                System.out.println("added " + qty + " x " + additemname + " to cart.\n");
                            }
                        }
                    }
                }
            }

            if (choice == 4) {
                displaycart(cartitems, cartqty, cartcount, itemnames, itemprices);
            }

            if (choice == 5) {
                if (cartcount == 0) {
                    System.out.println("\nyour cart is emty!\n");
                } else {
                    displaycart(cartitems, cartqty, cartcount, itemnames, itemprices);

                    System.out.print("procede with checkout? (y/n): ");
                    String confirm = scan.nextLine();

                    if (confirm.equalsIgnoreCase("y") == false) {
                        System.out.println("checkout cancelled.\n");
                    } else {
                        boolean stockavailable = true;
                        for (int i = 0; i < cartcount; i++) {
                            int invindex = findindexininventory(itemnames, cartitems[i]);
                            if (cartqty[i] > itemstock[invindex]) {
                                System.out.println("insufficient stock for " + cartitems[i] + "! only " + itemstock[invindex] + " available.");
                                stockavailable = false;
                            }
                        }

                        if (stockavailable == false) {
                            System.out.println("checkout cancelled due to insufficent stock.\n");
                        } else {
                            double[] linetotals = new double[cartcount];

                            System.out.println("\n╔═══════════════════════════════╗");
                            System.out.println("║          reciept              ║");
                            System.out.println("╚═══════════════════════════════╝");

                            for (int i = 0; i < cartcount; i++) {
                                int invindex = findindexininventory(itemnames, cartitems[i]);
                                double linetotal = itemprices[invindex] * cartqty[i];
                                linetotals[i] = linetotal;

                                System.out.printf("%-15s x%-3d @ $%-5.2f = $%.2f%n",
                                        cartitems[i], cartqty[i], itemprices[invindex], linetotal);
                            }

                            System.out.println("─────────────────────────────────");

                            double subtotal = sum(linetotals);
                            double taxrate = 0.06;
                            double tax = subtotal * taxrate;
                            double total = subtotal + tax;

                            System.out.printf("subtotal:            $%.2f%n", subtotal);
                            System.out.printf("tax (6%%):            $%.2f%n", tax);
                            System.out.printf("total:               $%.2f%n", total);
                            System.out.println("═════════════════════════════════\n");

                            for (int i = 0; i < cartcount; i++) {
                                int invindex = findindexininventory(itemnames, cartitems[i]);
                                itemstock[invindex] = itemstock[invindex] - cartqty[i];
                            }

                            cartcount = 0;

                            System.out.println("thank you for your purchace!\n");
                        }
                    }
                }
            }

            if (choice == 6) {
                System.out.println("\nthank you for visiting the school store. goodby!\n");
                isrunning = false;
            }
        }

        scan.close();
    }
}