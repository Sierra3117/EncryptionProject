package source;
import java.math.*;
public class EncryptDecrypt {
	
	
	//data type is too small
	public BigInteger Encrypt(int E, int n, int UnEncryptedVal) { // Encrypt key, product of primes and value to be encrypted
		BigInteger Temp1;// temporary cast value
		BigInteger PrimesProduct = BigInteger.valueOf(n);
		Temp1 = BigInteger.valueOf((long) UnEncryptedVal)
				.pow(E)
				.mod(PrimesProduct);
		return(Temp1);
	}
	
	public BigInteger Decrypt(int d, int n, BigInteger encrypted) {
		BigInteger Temp = encrypted;
		BigInteger PrimesProduct = BigInteger.valueOf(n);
		Temp = encrypted
				.pow(d)
				.mod(PrimesProduct);

		return(Temp);
	}

}

