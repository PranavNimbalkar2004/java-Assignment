// 5.Accept two numbers and print arithmetic and harmonic mean of the two numbers. (Hint: AM=(a+b)/2, HM = ab/(a+b)) 

import java.util.Scanner;
public class Arithmetic&HarmonicMeanof2No{
  
  public static void main(String[] args)
  {
    float n1,n2,arithmetic,hm;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Two No :");
    n1=sc.nextFloat();
    n2=sc.nextFloat();
    arithmetic=(n1+n2)/2;
    hm = (2 * n1 * n2) / (n1 + n2);
    System.out.println("Arithmetic mean"+arithmetic);
    System.out.println("Harmonic mean"+hm);
  }
}