import java.util.*;

public class Test001 {
	void dis()
	{
	
	Scanner s = new Scanner(System.in);
	System.out.println("Enter a value for a:");
	int a = s.nextInt();
	
	System.out.println("Enter a value for b:");
	int b = s.nextInt();
	
	int c = a+b;
	int d = a-b;
	int e = a*b;
	int f = a/b;
	int g = a%b;
	System.out.println("Add= "+c);
	System.out.println("Sub= "+d);
	System.out.println("Mul= "+e);
	System.out.println("Div= "+f);
	System.out.println("Rem= "+g);

	
	}
}
