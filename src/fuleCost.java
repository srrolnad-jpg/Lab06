import java.util.Scanner;


public class fuleCost {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        double gallons = 0;
        double efficency = 0;
        double price = 0;
        double costPer100 = 0;
        double distance = 0;
        String trash = "";
        boolean done  = false;


        while (!done) {
            System.out.println("What are the gallons in your gas tank?:");
            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                break;
            }
            done = false;


        } while (!done) {
            System.out.println("What is the efficency in miles per a gallon?:");
            if (in.hasNextDouble()) {
                efficency = in.nextDouble();
                break;
            }
            done = false;

        } while (!done) {
                        System.out.println("What is the price?:");
                        if (in.hasNextDouble()) {
                            price = in.nextDouble();
                            break;
                        } else {
                            trash = in.next();
                            System.out.println("invlad input. Try again");
                        }
                    }


                        costPer100 = (100.0 / efficency) * price;
                        distance = (gallons * efficency);
                        System.out.println("Cost per 100 miles:$" + costPer100);
                        System.out.println("Max distance" + distance + "miles");

                    }
                }








