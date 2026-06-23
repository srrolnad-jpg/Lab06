import java.util.Scanner;


public class rectangleInfo {
    public static void main(String[] args) {


        Scanner in = new Scanner(System.in);
        double height = 0.0;
        double width = 0.0;
        String trash = "";
        double area = 0;
        double permiter = 0;
        double diagonal = 0;
        boolean done = false;

        System.out.println("What is the height?");
        if (in.hasNextDouble()) {
            height = in.nextDouble();

            System.out.println("What is the Width?");
            if (in.hasNextDouble()) {
                width = in.nextDouble();

            }
        }

                area = width * height;
                permiter = 2 * (width + height);
                diagonal = Math.sqrt((width * width) + (height * height));

                System.out.println("Area is:" + area);
                System.out.println("Perimiter is:" + permiter);
                System.out.println("Diagonal is:" + diagonal);
            }
        }






