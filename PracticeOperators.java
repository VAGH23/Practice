import java.util.Scanner();


class PracticeOperators
{
	public static void main(String arg[])
	{
		Scanner sv = new Scanner(System.in);
		
		System.out.println("Enter the 1st NO. : ");
				int a = sv.nextInt();

		System.out.println("Enter the 2st NO. :");
				int b = sv.nextInt();

		
		System.out.println("Addition of: "+ (a+b));
		System.out.println("Substraction of: "+ (a-b));
		System.out.println("Multiplication of: "+ (a*b));
		System.out.println("Division of: "+ (a/b));
		System.out.println("Modular Division of: "+ (a%b));
		System.out.println("Double Equalsto of: "+ (a==b));
		System.out.println("Not equalsto of: "+ (a!=b));
		System.out.println("Greater of: "+ (a>b));
		System.out.println("Lessthan of: "+ (a<b));
		System.out.println("Greaterthan or equalsto of: "+ (a>=b));
		System.out.println("Lessthan or equalsto of: "+ (a<=b));
		
	}
}