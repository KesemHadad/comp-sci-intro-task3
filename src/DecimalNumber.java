public class DecimalNumber {

    //----------------Fields------------------
    private String decimalValue;


    //----------------Constructors------------------

    //Task 1.6
    // 'value' is a string representing a valid decimal number.
    // Constructs a DecimalNumber with the given decimal string value
    public DecimalNumber(String value) {
        // ---------------write your code BELOW this line only! ------------------
        if (legalNumericString(value, 10))
            decimalValue = value;
        else
            throw new IllegalArgumentException("invalid input");
        // ---------------write your code ABOVE this line only! ------------------
    }

    //Task 1.7
    // 'value' is a string representing a valid number in the given 'base' (2, 8, or 10).
    // Constructs a DecimalNumber by converting the given value from the specified base to decimal.
    public DecimalNumber(String value, int base) {
        // ---------------write your code BELOW this line only! ------------------
        if(base == 10)
            decimalValue = value;
        else if (base == 8)
            decimalValue = octalToDecimal(value);
        else if (base == 2)
            decimalValue = binaryToDecimal(value);
        else
            throw new IllegalArgumentException("invalid input");
        // ---------------write your code ABOVE this line only! ------------------
    }


    //----------------Public Methods------------------
    // Increments decimalValue by 1.
    public void increment() {
        this.decimalValue = decimalIncrement(this.decimalValue);
    }

    // Multiplies decimalValue by 2.
    public void multiplyByTwo() {
        this.decimalValue = decimalDouble(this.decimalValue);
    }

    // Returns the decimal number as a string.
    public String toString() {

        return decimalValue;

    }

    // No assumptions
    // Compares this DecimalNumber to another for equality based on their decimal values. If other is null, should return false.
    public boolean equals(Object other) {
        boolean equals = false;
        if (other instanceof DecimalNumber) {
            equals = this.decimalValue.equals(((DecimalNumber) other).decimalValue);
        }
        return equals;
    }


    //----------------Private Static Functions------------------
    // No assumptions
    // Converts the character 'c' to its integer value, returns -1 if 'c' is not a decimal digit.
    private static int toInt(char c) {
        return "0123456789".indexOf(c);
    }

    //Task 1.1
    // No assumptions
    // Checks if 's' is a valid numeric string in the specified 'base', and if 1<'base'<=10.
    private static boolean legalNumericString(String s, int base) {
        boolean ans = true;
        // ---------------write your code BELOW this line only! ------------------
        if (base <= 1 || base > 10)     // TODO What about checking if s is null or empty? clause 1 of the definition
            ans = false;
        else {
            for (int i = 0; i < s.length() && ans; i = i + 1) {
                if (toInt(s.charAt(i)) >= base || toInt(s.charAt(i)) == -1)
                    ans = false;
            }
        }
        // TODO Notice you didn't check for clause 3
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }

    //Task 1.2
    // 's' is a string representing a valid decimal number.
    // Increments the number represented by 's' by 1 and returns the result as a string.
    private static String decimalIncrement(String s) {
        String ans = "";
        // ---------------write your code BELOW this line only! ------------------
        if (!legalNumericString(s, 10))
            throw new IllegalArgumentException("invalid input");
        // TODO Concatenation with an empty string is redundant, but this would render their initial line redundant as well so IDK
        ans = ans.concat(decimalIncrement(s, 1));
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }

    //Task 1.2
    // 's' is a string representing a valid decimal number, 0<='carry'<=1.
    // Increments the number represented by 's' by 'carry'.
    private static String decimalIncrement(String s, int carry) {
        String ans = "";
        // ---------------write your code BELOW this line only! ------------------
        Integer sum = toInt(s.charAt(0)) + carry;
        if (carry == 0)
            ans = s;
        else if (s.length() == 1) {
            if(sum < 10)
                ans = sum.toString();
            else
                ans = "01";
        }
        else if (sum == 10)
            ans = "0" + decimalIncrement(s.substring(1), carry);
         else
            ans = sum.toString() + decimalIncrement(s.substring(1), 0);
        ;    // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }
    private static String decimalIncrementAmit(String s, int carry) {
        String ans = "";
        // ---------------write your code BELOW this line only! ------------------
        if (carry == 0)
            return ans;
        if (s.isEmpty())
            return "1";     // carry to int
        int sum = toInt(s.charAt(0)) + carry;
        int nextCarry = (int)(sum / 10);
        Integer currentDigit = sum % 10;

        return currentDigit.toString().concat(
                decimalIncrement(s.substring(1), nextCarry)
        );

    }

    //Task 1.3
    // 's' is a string representing a valid decimal number.
    // Doubles the decimal number represented by 's' and returns the result as a string.
    private static String decimalDouble(String s) {
        String ans = "";
        // ---------------write your code BELOW this line only! ------------------
        if (!legalNumericString(s, 10))
            throw new IllegalArgumentException("invalid input");
        ans = ans.concat(decimalDouble(s, 0));
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }

    //Task 1.3
    // 's' is a string representing a valid decimal number, 0<='carry'<=1
    // Doubles the decimal number represented by 's', and adds to it the 'carry'
    private static String decimalDouble(String s, int carry) {
        String ans = "";
        // ---------------write your code BELOW this line only! ------------------
        Integer doubleDigit = (toInt(s.charAt(0)) * 2) + carry;
        Integer moduloDoubleByTen = doubleDigit % 10;
        if (s.length() == 1) {
            if (doubleDigit >= 10)
                ans = moduloDoubleByTen.toString() + "1";
            else
                ans = doubleDigit.toString();
        }
        else if (doubleDigit < 10)
            ans = doubleDigit.toString() + decimalDouble(s.substring(1), 0);
        else
            ans = moduloDoubleByTen.toString() + decimalDouble(s.substring(1), 1);
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }

    //Task 1.4
    // 's' is a string representing a valid binary number.
    // Converts a binary string 's' to its decimal string representation.
    private static String binaryToDecimal(String s) {
        String ans = "";
        // ---------------write your code BELOW this line only! ------------------
        if (s.length() == 1)
            ans = s;
        else if (s.charAt(0) == '1')
            ans = decimalIncrement(decimalDouble(binaryToDecimal(s.substring(1))));
        else
            ans = decimalDouble(binaryToDecimal(s.substring(1)));
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }


    //Task 1.5
    // 's' is a string representing a valid octal number.
    // Converts an octal string 's' to its decimal string representation.
    private static String octalToDecimal(String s) {
        String ans = "";
        // ---------------write your code BELOW this line only! ------------------
        if (s.length() == 1)
            ans = s;
        else
            ans = stringPlus(stringTimes(octalToDecimal(s.substring(1)), 3), toInt(s.charAt(0)));
        // ---------------write your code ABOVE this line only! ------------------
        return ans;
    }

    // 's' is a string representing a valid octal number.
    //num is a number int.
    // Ads num value to the value of the string number.
    private static String stringPlus(String s, int num) {
        String finalNumber = "";
        for (int i = 1; i <= num; i = i + 1) {
            s = decimalIncrement(s);
        }
        finalNumber = s;
        return finalNumber;
    }

    // 's' is a string representing a valid octal number.
    // number is an int.
    // Multiply value of the string by 2 for number of times.
    private static String stringTimes(String s, int number) {
        String finalNumber = "";
        for (int i = 1; i <= number; i = i + 1) {
            s = decimalDouble(s);
        }
        finalNumber = s;
        return finalNumber;
    }
}
