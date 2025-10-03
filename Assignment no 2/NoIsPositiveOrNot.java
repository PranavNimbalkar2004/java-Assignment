import java.util.Scanner;
public class NoIsPositiveOrNot{

   public static void main(String[] args)
    {
	int no;
	Scanner sc = new Scanner(System.in);
	no=sc.nextInt();
	if(no>0)
	   System.out.println("No is Positive");
	else
	   System.out.println("No is not Positive");
     }
   }