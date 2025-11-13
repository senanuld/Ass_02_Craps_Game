import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


                Random random = new Random();
                Scanner scanner = new Scanner(System.in);
                String inp;
                do {

                    int num1 = random.nextInt(6) + 1;
                    int num2 = random.nextInt(6) + 1;
                    int sum = num1 + num2;

                    System.out.println("Die 1 = " + num1);
                    System.out.println("Die 2 = " + num2);
                    System.out.println("Sum  = " + sum);

                    if (sum == 2 || sum == 3 || sum == 12)
                        System.out.println("Craps You loss");

                    else if (sum == 7 || sum == 11)
                        System.out.println("Natural You win");

                    else {
                        System.out.println("Trying for point");

                        while (sum != 7 && sum != 11 && sum != 2 && sum != 3 && sum != 12) {

                            num1 = random.nextInt(6) + 1;
                            num2 = random.nextInt(6) + 1;
                            sum = num1 + num2;
                            System.out.println("Die 1 = " + num1);
                            System.out.println("Die 2 = " + num2);
                            System.out.println("Sum  = " + sum);
                        }

                        if (sum == 7)
                            System.out.println("Received a seven and lost");

                        else
                            System.out.println("Made point and won");
                    }

                    System.out.println("Do you want to play again (Y/n)");

                    inp = scanner.next();
                }while (inp.equals("Y") || inp.equals("y"));
            }
        }








