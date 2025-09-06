import java.util.*;
public class Main {
	public static void printFact(int n, int fact) {
			if(n == 0) {
			System.out.print(fact);
			return;
			}
			fact *= n--;
			printFact(n,fact);
		}
	
	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int n = sc.nextInt();
			
			printFact(n,1);
	}
}