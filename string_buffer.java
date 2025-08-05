package hmproject;
import java.util.*;;
public class string_buffer {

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
			
		}
	      
	}


