import java.math.BigInteger;

public class TestBigIntegerOperations {
    public static void main(String[] args) {
        BigInteger num1 = BigInteger.ONE;
        BigInteger num2 = BigInteger.ZERO;
        BigInteger num3 = new BigInteger("-3");
        BigInteger num4 = new BigInteger("99999");
        BigInteger num5 = new BigInteger("7");
        BigInteger num6 = new BigInteger("8");
        BigInteger num7 = new BigInteger("71");
        BigInteger num8 = new BigInteger("2");
        BigInteger num9 = new BigInteger("3");
        BigInteger num10 = new BigInteger("6");
        BigInteger num11 = new BigInteger("18");
        BigInteger num12 = new BigInteger("9");
        BigInteger num13 = new BigInteger("22");
        BigInteger num14 = new BigInteger("33");


        System.out.println("testSumSmaller - 2.1");
        testSumSmaller(num1, num2);
        testSumSmaller(num2, BigInteger.ZERO);
        testSumSmaller(num3, BigInteger.ZERO);
        testSumSmaller(num4, new BigInteger("4999850001"));
        testSumSmaller(num5, new BigInteger("21"));

        System.out.println("");
        System.out.println("testPrintRandoms - 2.2");
        BigIntegerOperations.printRandoms(3);

        System.out.println("");
        System.out.println("testIsPrime - 2.3");
        testIsPrime(num1, false);
        testIsPrime(num2, false);
        testIsPrime(num6, false);
        testIsPrime(num5, true);
        testIsPrime(num4, false);
        testIsPrime(num7, true);

        System.out.println("");
        System.out.println("testRandomPrime - 2.4");
        testRandomPrime(2, true);
        System.out.println(BigIntegerOperations.randomPrime(3));
        System.out.println(BigIntegerOperations.randomPrime(10));

        System.out.println("");
        System.out.println("testIsValidPrimesArray - 2.5");
        BigInteger[] primes0 = {};
        testIsValidPrimesArray(primes0, true);
        BigInteger[] primes1 = {num8, num5, num7};
        testIsValidPrimesArray(primes1, true);
        BigInteger[] primes2 = {num8, num7, num5};
        testIsValidPrimesArray(primes2, false);//out of order
        BigInteger[] primes3 = {num7, num5, num8};
        testIsValidPrimesArray(primes3, false);//out of order
        BigInteger[] primes4 = {num8, num7, num6};
        testIsValidPrimesArray(primes4, false);//with composites +out of order
        BigInteger[] primes5 = {num8, num6, num7};
        testIsValidPrimesArray(primes5, false);//with composites

        System.out.println("");
        System.out.println("testCanFactorizeToTarget - 2.6");
        BigInteger[] primes6 = {num8, num9};
        testCanFactorizeToTarget(primes6, num10, true); // 2,3 -> 6
        testCanFactorizeToTarget(primes6, num6, true); // 2,3 -> 8
        testCanFactorizeToTarget(primes6, num11, true); // 2,3 -> 18
        testCanFactorizeToTarget(primes6, num12, true); // 2,3 -> 9

        testCanFactorizeToTarget(primes0, num5, false); // {} -> 7
        testCanFactorizeToTarget(primes6, num5, false); // 2,3 -> 7
        testCanFactorizeToTarget(primes6, num13, false); // 2,3 -> 22
        testCanFactorizeToTarget(primes6, num14, false); // 2,3 -> 33

        BigIntegerOperations.printFactorization(primes6, num10); // 2,3 -> 6
        BigIntegerOperations.printFactorization(primes6, num6); //  2,3 -> 8
        BigIntegerOperations.printFactorization(primes6, num11); // 2,3 -> 18
        BigIntegerOperations.printFactorization(primes6, num12); // 2,3 -> 9
        BigIntegerOperations.printFactorization(primes0, num5); //{} -> 7 -> X
        BigIntegerOperations.printFactorization(primes6, num5); // 2,3 -> 7 -> X
        BigIntegerOperations.printFactorization(primes6, num13); //2,3 -> 22 -> X
        BigIntegerOperations.printFactorization(primes6, num14); //2,3 -> 33 -> X



    }
    //Tests:
    public static void testSumSmaller(BigInteger n, BigInteger expectedOutput) {
        String result;
        if (BigIntegerOperations.sumSmaller(n).equals(expectedOutput)) {
            result = "Success";
        } else {
            result = "Failed";
        }
        System.out.println("Testing Constructor with decimal string: input = " + n +
                "; Expected output = " + expectedOutput + "; --> " + result);
    }
    public static void testIsPrime(BigInteger n, boolean expectedOutput) {
        String result;
        if (BigIntegerOperations.isPrime(n)==(expectedOutput)) {
            result = "Success";
        } else {
            result = "Failed";
        }
        System.out.println("Testing Constructor with decimal string: input = " + n +
                "; Expected output = " + expectedOutput + "; --> " + result);
    }
    public static void testRandomPrime(int n, boolean  expectedOutput) {
        String result;
        if (BigIntegerOperations.isPrime(BigIntegerOperations.randomPrime(n)) == (expectedOutput)) {
            result = "Success";
        } else {
            result = "Failed";
        }
        System.out.println("Testing Constructor with decimal string: input = " + n +
                "; Expected output = " + expectedOutput + "; --> " + result);
    }
    public static void testIsValidPrimesArray(BigInteger[] primes, boolean expectedOutput) {
        String result;
        if (BigIntegerOperations.isValidPrimesArray(primes) == (expectedOutput)) {
            result = "Success";
        } else {
            result = "Failed";
        }
        System.out.println("Testing Constructor with decimal string: input = " + primes +
                "; Expected output = " + expectedOutput + "; --> " + result);
    }
    public static void testCanFactorizeToTarget(BigInteger[] primes ,BigInteger n,  boolean expectedOutput) {
        String result;
        if (BigIntegerOperations.canFactorizeToTarget(primes, n) == (expectedOutput)) {
            result = "Success";
        } else {
            result = "Failed";
        }
        System.out.println("Testing Constructor with decimal string: input = " + primes + n +
                "; Expected output = " + expectedOutput + "; --> " + result);
    }


}
