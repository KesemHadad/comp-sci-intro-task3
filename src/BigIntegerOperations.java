import java.math.BigInteger;
import java.util.Random;

public class BigIntegerOperations {
    //Task 2.1
    //Assumes n!=null
    //Returns the sum of positive integers smaller than n
    public static BigInteger sumSmaller(BigInteger n) {
        BigInteger sum = null;
        // ---------------write your code BELOW this line only! ------------------
        if (n.compareTo(BigInteger.ONE) <= 0)
            sum = new BigInteger("0");
        else {
            sum = BigInteger.ZERO;
            for (BigInteger i = BigInteger.ONE; n.compareTo(i) > 0; i = i.add(BigInteger.ONE)) {
                sum = sum.add(i);
            }
        }
        // ---------------write your code ABOVE this line only! ------------------
        return sum;
    }

    //Task 2.2
    //Assumes n>=0
    //prints n pseudo-random numbers
    public static void printRandoms(int n) {
        // ---------------write your code BELOW this line only! ------------------
        if (n < 0)
            throw new IllegalArgumentException();
        else {
            Random random = new Random();
            for (int i = 1; i <= n; i = i + 1) {
                System.out.println(random.nextInt());
            }
        }
        // ---------------write your code ABOVE this line only! ------------------
    }

    //Task 2.3
    // Assumes n!=null and n>=0
    //Returns true iff n is a prime number
    public static boolean isPrime(BigInteger n) {
        boolean ans = true;
        // ---------------write your code BELOW this line only! ------------------
        if (n == null || n.compareTo(BigInteger.ZERO) < 0)
            throw new IllegalArgumentException();
        else {
            if (n.compareTo(BigInteger.ONE) == 0 || n.compareTo(BigInteger.ZERO) == 0)
                ans = false;
            for (BigInteger i = new BigInteger("2"); (i.multiply(i)).compareTo(n) <= 0 && ans; i = i.add(BigInteger.ONE)) {
                if (n.remainder(i).compareTo(BigInteger.ZERO) == 0)
                    ans = false;
            }
        }
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }

    //Task 2.4
    //Assumes n>1
    //Returns a randomly chosen prime number, smaller than 2^n
    public static BigInteger randomPrime(int n) {
        BigInteger myRand = null;
        // ---------------write your code BELOW this line only! ------------------
        if (n <= 1)
            throw new IllegalArgumentException();
        boolean isprime = false;
        while (!isprime) {
            Random random = new Random();
            myRand = new BigInteger(n, random);
            if (isPrime(myRand))
                isprime = true;
        }
        // ---------------write your code ABOVE this line only! ------------------
        return myRand;
    }

    //Task 2.5
    // No assumptions
    //Returns false if primes==null, or is not sorted, or includes duplicates, or includes a composite number
    public static boolean isValidPrimesArray(BigInteger[] primes) {
        boolean isValid = true; // Assume the array is valid initially
        // ---------------write your code BELOW this line only! ------------------
        if (primes == null)
            isValid = false;
        for (int i = 1; i < primes.length && isValid; i = i + 1) {
            if (!isPrime(primes[i]))
                isValid = false;
            if (i < primes.length - 1 && primes[i].compareTo(primes[i + 1]) == 1)
                isValid = false;
            for (int j = i + 1; j < primes.length && isValid; j = j + 1) {
                if (primes[i].compareTo(primes[j]) == 0)
                    isValid = false;
            }
        }
        // ---------------write your code ABOVE this line only! ------------------
        return isValid;
    }


    //Task 2.6
//Assumes primes != null, n !=null, and n>1. 'primes' is sorted, and includes only unique prime numbers.
//Returns true iff n can be expressed as a product of prime numbers from primes
    public static boolean canFactorizeToTarget(BigInteger[] primes, BigInteger n) {
        boolean ans = true;
        // ---------------write your code BELOW this line only! ------------------
        if (n == null || n.compareTo(BigInteger.ONE) < 1 || !isValidPrimesArray(primes))
            ans = false;
        else
            ans = canFactorizeToTarget(primes, n, 0);
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }

    private static boolean canFactorizeToTarget(BigInteger[] primes, BigInteger n, int index) {
        boolean ans;
        // ---------------write your code BELOW this line only! ------------------
        if (n.compareTo(BigInteger.ONE) == 0)
            ans = true;
        else if (index >= primes.length)
            ans = false;
        else if (n.remainder(primes[index]).compareTo(BigInteger.ZERO) == 0) {
            ans = canFactorizeToTarget(primes, n.divide(primes[index]), index) ||
                    canFactorizeToTarget(primes, n.divide(primes[index]), index + 1);
        } else
            ans = canFactorizeToTarget(primes, n, index + 1);
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }

    //Task 2.7
//Assumes primes != null, n !=null, and n>1. 'primes' is sorted, and includes only unique prime numbers.
//If n can be expressed as a product of prime numbers from primes, it prints the numbers in the factorization
    public static void printFactorization(BigInteger[] primes, BigInteger n) {
        // ---------------write your code BELOW this line only! ------------------
        if (n != null && n.compareTo(BigInteger.ONE) == 1 && isValidPrimesArray(primes) && canFactorizeToTarget(primes, n)) {
            System.out.println(printFactorization(primes, n, 0, 0));
        }
        // ---------------write your code ABOVE this line only! ------------------
    }

    public static String printFactorization(BigInteger[] primes, BigInteger n, int index, int amount) {
        // ---------------write your code BELOW this line only! ------------------
        String ans = "";
        if (n.compareTo(BigInteger.ONE) == 0 || index >= primes.length)
            ans = "";
        else if (n.remainder(primes[index]).compareTo(BigInteger.ZERO) == 0) {
            if (amount == 0)
                ans = primes[index].toString() +
                        printFactorization(primes, n.divide(primes[index]), index, amount + 1);

            else
                ans = "," + primes[index].toString() +
                        printFactorization(primes, n.divide(primes[index]), index, amount + 1);
        } else
            ans = printFactorization(primes, n, index + 1, amount);
        return ans;
        // ---------------write your code ABOVE this line only! ------------------
    }

}
