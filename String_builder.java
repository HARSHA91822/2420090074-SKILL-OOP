package hmproject;

import java.util.Scanner;

public class String_builder {
	public static void main() {
		StringBuilder s2=new StringBuilder();
		StringBuilder s1=new StringBuilder("this is harsha");
		
		
		Scanner r=new Scanner(System.in);
		System.out.println("enter a string");
		String str=r.nextLine();
		StringBuilder s=new StringBuilder(str);
		
		s.append(" hello");
		System.out.println(s);
		System.out.println(s.insert(3,"hello "));
		System.out.println(s1.reverse());
		System.out.println(s.replace(1,6,"java"));
		System.out.println(s.delete(5, 10));
		System.out.println(s.capacity());
		s1.setCharAt(2, 'a');
		System.out.println(s1);
		System.out.println(s1.substring(5));
		System.out.println(s1.substring(5, 8));
		System.out.println(s1.deleteCharAt(5));
		String str1=s.toString();
		System.out.println(str1);
	}
      
}
