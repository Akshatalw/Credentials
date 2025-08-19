package credentials;
import java.util.*;

public class Credtential {
	

	public static void main(String[] args) {
		Credtential j=new Credtential();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter firstname : ");
		String s1=sc.next();
		System.out.println("enter lastname : ");
		String s2=sc.next();
		System.out.println("enter department : ");
		String dept1=sc.next();
		String email=s1.toLowerCase()+s2.toLowerCase()+dept1.toLowerCase()+"@skit.org.in";
		System.out.println("email : "+email);
		
		
		System.out.println("Determining the department:");
		System.out.println("1. CSE\n2. ISE\n3. AIML");
		System.out.println("Department : "+dept1);
		 String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%";
	        String password = "";

	        for (int i = 0; i < 8; i++) {  // 8-character password
	            int rand = new Random().nextInt(chars.length());
	            password += chars.charAt(rand);
	        }

	        System.out.println("Password: " + password);
        
		   
	}

}
