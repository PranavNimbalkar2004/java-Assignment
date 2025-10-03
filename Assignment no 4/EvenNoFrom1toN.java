
//13.	Write a program to print even numbers from 1 to N (or numbers) 


import java.util.Scanner;
public class EvenNoFrom1toN{
    public static void main(String[] args){
	int n,i;
	Scanner sc = new Scanner(System.in);
	System.out.println("Eter a No :");
	n=sc.nextInt();
	if(n<1)
	System.out.println("number must be greater than 1");
	System.out.println("Even No :");
	for(i=0;i<n;i++)
	{
	   if(i%2==0)
		System.out.println(i);
	}
    }
}