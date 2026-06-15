class Main {
    void main() {
        int numToExamine = 2;
        if (numToExamine % 2 == 0) {
            System.out.println(numToExamine + " is Even");
        } else {
            System.out.println(numToExamine + " is Odd");
        }
    }
}

// A program that takes an integer (java int) and uses the modulo function to indicate
// if the number is odd or even. Since we can't do input in java yet, just hard code
// the value for the input as a variable instantiation.
//(Instead of inputting the value which we can't do yet, set the value in the code.
//int numToExamine = 2; program will then determine that since 2 mod 2 is 0 that numToExamine is Even.