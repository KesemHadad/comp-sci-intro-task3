public class TestDecimalNumber {
    public static void main(String[] args) {
        // Test Constructor with decimal string

        testConstructorWithDecimalString("321", "321");
        testConstructorWithDecimalString("0", "0");

        // Test increment() method
        DecimalNumber numb1 = new DecimalNumber("321");
        DecimalNumber numb2 = new DecimalNumber("921");
        DecimalNumber numb3 = new DecimalNumber("9");
        testIncrementMethod(numb1, "421");
        testIncrementMethod(numb2, "031");
        testIncrementMethod(numb3, "01");

        // Test multiplyByTwo() method
        DecimalNumber num1 = new DecimalNumber("421");
        DecimalNumber num2 = new DecimalNumber("9");
        DecimalNumber numbb3 = new DecimalNumber("5");
        DecimalNumber numbb4 = new DecimalNumber("0");
        DecimalNumber numbb5 = new DecimalNumber("3");
        DecimalNumber numbb6 = new DecimalNumber("999");
        testMultiplyByTwoMethod(num1, "842");
        testMultiplyByTwoMethod(num2, "81");
        testMultiplyByTwoMethod(numbb3, "01");
        testMultiplyByTwoMethod(numbb4, "0");
        testMultiplyByTwoMethod(numbb5, "6");
        testMultiplyByTwoMethod(numbb6, "8991");


        // Test Constructor with binary string
        testConstructorWithBaseString("1011", 2, "31");
        testConstructorWithBaseString("0", 2, "0");
        testConstructorWithBaseString("1", 2, "1");
        testConstructorWithBaseString("1111111", 2, "721");


        // Test Constructor with octal string
        testConstructorWithBaseString("71", 8, "51");
        testConstructorWithBaseString("7", 8, "7");
        testConstructorWithBaseString("36", 8, "15");
        testConstructorWithBaseString("0", 8, "0");
        testConstructorWithBaseString("7777", 8, "5904");
        testConstructorWithBaseString("07777", 8, "06723");



        // Test equals() method
        DecimalNumber num22 = new DecimalNumber("842");
        DecimalNumber num3 = new DecimalNumber("842");
        DecimalNumber num4 = new DecimalNumber("942");
        testEqualsMethod(num22, num3, true);
        testEqualsMethod(num22, num4, false);


        // Additional tests

        // Students are encouraged to add more test cases to thoroughly test their implementations
    }


    // Test Constructor with decimal string
    public static void testConstructorWithDecimalString(String input, String expectedOutput) {
        String result;
        DecimalNumber num = new DecimalNumber(input);
        if (num.toString().equals(expectedOutput)) {
            result = "Success";
        } else {
            result = "Failed";
        }
        System.out.println("Testing Constructor with decimal string: input = " + input +
                "; Expected output = " + expectedOutput + "; --> " + result);
    }

    // Test increment() method
    public static void testIncrementMethod(DecimalNumber num, String expectedOutput) {
        String result;
        num.increment();
        if (num.toString().equals(expectedOutput)) {
            result = "Success";
        } else {
            result = "Failed";
        }
        System.out.println("Testing increment() method: after increment = " + num +
                "; Expected output = " + expectedOutput + "; --> " + result);
    }

    // Test multiplyByTwo() method
    public static void testMultiplyByTwoMethod(DecimalNumber num, String expectedOutput) {
        String result;
        num.multiplyByTwo();
        if (num.toString().equals(expectedOutput)) {
            result = "Success";
        } else {
            result = "Failed";
        }
        System.out.println("Testing multiplyByTwo() method: after multiplyByTwo = " + num +
                "; Expected output = " + expectedOutput + "; --> " + result);
    }

    // Test Constructor with binary or octal string
    public static void testConstructorWithBaseString(String input, int base, String expectedOutput) {
        String result;
        DecimalNumber num = new DecimalNumber(input, base);
        if (num.toString().equals(expectedOutput)) {
            result = "Success";
        } else {
            result = "Failed";
        }

        String baseName = "";
        if (base == 2) {
            baseName = "binary";
        } else if (base == 8) {
            baseName = "octal";
        } else {
            baseName = "unknown";
        }

        System.out.println("Testing Constructor with " + baseName + " string: input = " + input +
                ", base = " + base + "; Expected output = " + expectedOutput + "; --> " + result);
    }

    // Test equals() method
    public static void testEqualsMethod(DecimalNumber num1, DecimalNumber num2, boolean expectedOutput) {
        String result;
        boolean actualOutput = num1.equals(num2);
        if (actualOutput == expectedOutput) {
            result = "Success";
        } else {
            result = "Failed";
        }
        System.out.println("Testing equals() method: num1 = " + num1 + ", num2 = " + num2 +
                "; Expected output = " + expectedOutput + "; --> " + result);
    }
}
