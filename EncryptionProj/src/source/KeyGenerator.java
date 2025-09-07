package source;
import java.math.BigInteger;

public class KeyGenerator {
	//Credit to users/2900738/eric on stack overflow
	public int gcd(int p, int q) {
	    if (q == 0) {
	        return p;
	    }
	    return gcd(q, p % q);
	}
	
	public boolean coprime(int p, int q) {
	    return (gcd(p, q) == 1);
	}
	
	
	//TURN INTO BIG INT Version
	public int modInverse(long Ekey, long EPFval)//Ekey = Encrypt key EPFval = Euler phi thing
    {
		//made my own but it was 16 lines long, this one is better	
		//GeeksforGeeks
        for (int X = 1; X < EPFval; X++)
            if (((Ekey % EPFval) * (X % EPFval)) % EPFval == 1)
                return X;
        return 1;
    }
	
	public int generateE(int EPFentry, int primeMult) {//primeMult = product of the 2 primes
		PrimeNumberGenerator PriGenerator = new PrimeNumberGenerator();//generate possible Encrypt key
		System.out.println("E key gen here");
		boolean found = false;//turns true when suitable E val is found
		int e = 0;//init
		while ((found != true) && (e == 0)) {
			int CoPrime = PriGenerator.CreatePri(EPFentry);
			if ((coprime( CoPrime, primeMult) == true) & (coprime(CoPrime, EPFentry) == true)){ 
				/** E must be greater than 1 and less than EPF value 
				 	E and EPF must also have the greatest Greatest Common Divisor of one
				  **/
				found = true;
				System.out.println("Found is true");
				e = CoPrime;
			}
		}
		System.out.println("E key gen done");
		return e;
	}
	
}
