import java.util.Scanner;

class Activity {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter your string: ");
        String str = scn.nextLine();
        System.out.println("The string is: " + str);

        System.out.println("Enter your integer number: ");
        int num = scn.nextInt();
        System.out.println("The number is: " + num);

        System.out.println("Enter a floating number: ");
        float fnum = scn.nextFloat();
        System.out.println("The floating number is: " + fnum);

        if (num>0)
        {
            System.out.println("Number is nagative");
        }
        else
        {
            System.out.println("Number is Zero");
        }

        if (num != 0)
        {
            if (num%2 == 0)
            {
                System.out.println("It is even");
            }
            else
            {
                System.out.println("It is odd");
            }
        }
        else
        {
            System.out.println("Zero is an even number");
        }

        scn.close();
    }
}