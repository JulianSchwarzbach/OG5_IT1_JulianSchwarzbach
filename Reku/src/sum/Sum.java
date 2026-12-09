package sum;

import java.util.Scanner;


public class Sum {
	
 public static int summe(int n) {
	 if (n == 0) {
		return 0;
	} else {
    return n+ summe(n-1);
	}
	 
 }

 public static void main(String[] args) {
	  Scanner scanner = new Scanner(System.in);
      System.out.println("Bitte geben Sie die Zahl an:");
      int eingabe = scanner.nextInt();
     System.out.println(summe(eingabe));
      
}
 
}
