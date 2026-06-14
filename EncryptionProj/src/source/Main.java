package source;
import java.util.*;
import java.util.List;
import java.lang.Math;
import java.math.BigInteger;
import java.awt.*;
import java.awt.event.*;

public class Main {
	static boolean live = true;
	private static int RSAmod;//product of primes
	private int prime1;
	private int prime2;
	private int EPF;// Euler phi function 
	private static String UserString;
	private static int coprimeE;//encryption key
	private static int d;//decryption key is a double for some reason
	private static int userEntry;

	
	public   void KeyGen() {
		PrimeNumberGenerator PriGenerator = new PrimeNumberGenerator();
		KeyGenerator KeyGen = new KeyGenerator();
		prime1 = PriGenerator.CreatePri(500);
		do {
			prime2 = PriGenerator.CreatePri(500);
		}while (prime2 == prime1);
		RSAmod = prime1 * prime2;
		EPF =  (prime1-1)*(prime2-1);	
		coprimeE = KeyGen.generateE(EPF, RSAmod);//PriGenerator.CreatePri(EPF);
		d = KeyGen.modInverse(coprimeE, EPF);

	}
	
	public void reset() {
		RSAmod = 0;
		prime1 = 0;
		prime2 = 0;
		EPF = 0;
		coprimeE = 0;
		d = 0;
	}
	
	public void checkKeyGen() {
		KeyGen();
		if (d == coprimeE || d == 0 || d == 1 ) {
			reset();
			KeyGen();
		}
	}


	public void PrintString() {
		System.out.println("***********************");
		System.out.println("Generated values");
		System.out.println("-----------------");
		System.out.println("***********************");
		System.out.println("First prime is: ");
		System.out.println(prime1);
		System.out.println("Second prime is: ");
		System.out.println(prime2);
		System.out.println("Prime 1 x Prime 2: ");
		System.out.println(RSAmod);
		System.out.println("EPF: ");
		System.out.println(EPF);
		System.out.println("E: ");
		System.out.println(coprimeE);
		System.out.println("D: ");
		System.out.println(d);
		System.out.println("***********************");

	}
	
	public static void getInputInt() {
	    Scanner SC = new Scanner(System.in);  
		userEntry = SC.nextInt();  // Read user input
	    System.out.println("Entered value is: " + userEntry);
	    
	}
	
	public static List<Integer> getInputStr() {
	    Scanner SC = new Scanner(System.in);  
	    UserString = SC.nextLine(); // Read user input
	    if (UserString == "0") {
	    	live = false;
    		System.out.println("***********************");
			System.out.println("Goodbye");
			System.out.println("***********************");
	    }
		StringConverter Converter = new StringConverter();
	    System.out.println("Entered value is: " + UserString);
	    return Converter.convertString(UserString);
	    
	}		
	


	
	public static void main(String[] args) {
		Main main = new Main();
		main.checkKeyGen();
		System.gc();
		main.PrintString();
		BigInteger encrypted;
		EncryptDecrypt Call = new EncryptDecrypt();
		
	    Scanner SC = new Scanner(System.in);  
	    do {

			System.out.println("Enter value: ");
			List<Integer> WordIntForm = getInputStr();
			LinkedList<Integer> WordIntFormEncrypted = new LinkedList<Integer>();
			System.out.println("Word in Integer form: " + WordIntForm);
			
			for (int i = 0; i < WordIntForm.size(); i++) {
				encrypted = Call.Encrypt(coprimeE, RSAmod, WordIntForm.get(i));
				WordIntFormEncrypted.add(encrypted.intValue());

			}
			
			for (int i = 0; i < WordIntFormEncrypted.size(); i++) {
				System.out.println(WordIntFormEncrypted.get(i));
				System.out.println("Decrypted: " + Call.Decrypt(d, RSAmod, BigInteger.valueOf(WordIntFormEncrypted.get(i))));
			}
			
			System.out.println("Word in Encrypted form: " + WordIntFormEncrypted);			

	    	
	    } while (live == true) ;


	}
}
