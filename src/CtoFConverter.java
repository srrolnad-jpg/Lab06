
import java.util.Scanner;


public class CtoFConverter {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        double celsius = 0.0 ;
        double fahrenheit;
        String trash = "";


            while (true) {
                System.out.println("Entertempure in celsius:");
                if (in.hasNextDouble()) {
                    celsius = in.nextDouble();
                    break;
                } else {
                    trash = in.next();
                    System.out.println("invlad input. Try again");
                }
            }

                fahrenheit = (celsius * 9.0 / 5.0) + 32;
                System.out.println(" Fahrenheit:" + fahrenheit);

            }
            }

