//19.	Write a Program to convert lowercase letter into uppercase letter and vice versa.


import java.util.Scanner;
public class Convertchar
{
    public static void main(String[] args)
      char ch;
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter a character :");
      ch=sc.next().charAt(0);
      if(Character.isLowercase(ch)){
        ch=Character.touppercase(ch);
        System.out.println("Character In Uppercase : "+ch);
    }
      else if(character.isUppercase(ch)){
         ch=Character.toLowercase(ch);
         System.out.println("Character in Uppercase :"+ch);
    }
     else
          System.out.println("It is not an alphabet character");
   }
  }