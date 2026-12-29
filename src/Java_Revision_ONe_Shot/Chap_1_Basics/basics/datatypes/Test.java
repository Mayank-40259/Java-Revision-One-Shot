package Java_Revision_ONe_Shot.Chap_1_Basics.basics.datatypes;

//2). Variable and Datatypes with basic concepts of bits,bytes and classification :-
// Part.01 of Datatypes.


public class Test {
    public static void main(String[] args){
        System.out.println("OK");

        /*
          # Variable :- it is defined as the containers to contains and store
                        the data values along with specific datatypes
                        e.g. 1). int a = 1; & long b = 1;
                        whereas int and long it is data types names.
        */

        int a = 1;
        byte b = 1;
        short c = 1;
        long d = 1;

        System.out.println("when we add a and b as " + a + " + " + b + " = " + (a+b));

        System.out.println();

        /*
           # Data Types :- there are two types of datatypes :-
                            1).primitive datatypes and 2).non-primitive datatypes.

          # 1).Primitive Data-types :- it is pre-defined datatypes stores actual values.

          1). Integral Number :-
             byte(1 byte) , short(2 bytes) , int(4 bytes) & long(8 bytes)

          2). Decimal Number :-
                 float(4 bytes) , double(8 bytes)

          3). True/false or Yes/No :-
                 boolean(1 bit) or bool

          4). Characters :-
                 char(2 bytes)

       */

        // different-different use case of all four datatypes not one.
        //  as all are integral --> not.  because of its ranges.
        //  ex. Byte Ranges --> minvalue -128 niche koi value nahi kr sakte store as -129 Or -130....
        //                 --> maxvalue 127 ke upar koi value nahi store kr sakte as 128 Or 130.....
        // live example :- but some basic concepts b/w
        //                 bits and bytes [(1 byte = 8 bits) --> 2 bytes = 16 bits.]

    //# 1).Integeral Number Datatypes :-

        //1). Byte datatype. (written with variable as byte x = 1).
        //Range --> [-128 to 127] and (1 byte) . 1 byte x 8 bits = 8 bits
        // Used when storing small integer values.
        // e.g:-
        byte age = 22;
        byte temperature = 35;

        System.out.println("Byte Range:");
        System.out.println("----------------");

        byte x = 127;  // check 128 error aayega and -129 pe bhi ayega error.

        System.out.println("Example byte value: " + x);
        System.out.println("Minimum byte value: " + Byte.MIN_VALUE);  // -128 (8 bits)
        System.out.println("Maximum byte value: " + Byte.MAX_VALUE);  // 127

        System.out.println();

        // 2). Short datatype. (written with variable as short y = 2).
        //Range --> [-32768 to 32767] and (2 bytes). 2 byte x 8 bits = 16 bits.
        // Used for relatively small integer values.
        // e.g:-
        short salary = 25000;
        short year = 2026;

        System.out.println("Short Range:");
        System.out.println("---------------");

        short y = 2; // check 32768 error aayega and -32769 pe bhi ayega error.

        System.out.println("Example byte value: " + y);
        System.out.println("Minimum byte value: " + Short.MIN_VALUE);  // -32,768 (16 bits)
        System.out.println("Maximum byte value: " + Short.MAX_VALUE);  // 32,767

        System.out.println();

        // 3). Integer datatypes. (written with variables as int z = 1).
        // Range --> [-2147483648 to 2147483647] and (4 bytes). 4 byte x 8 bits = 32 bits.
        // Most commonly used integer data type.
        // Stores positive and negative whole numbers.
        // e.g:-
        int marks = 450;
        int population = 500000;

        System.out.println("Integer Range:");
        System.out.println("---------------");

        int z = 3; // check 2147483648 error aayega and -2147483649 pe bhi ayega error.

        System.out.println("Example Integer value: " + z);
        System.out.println("Minimum Integer value: " + Integer.MIN_VALUE);  // -2147483648 (32 bits)
        System.out.println("Maximum Integer value: " + Integer.MAX_VALUE);  // 2147483647

        //Note:- Integer is a class but int is primitive datatype.
        //       this is why Java is not pure object oriented programming language.
        System.out.println();

        // 4). Long datatypes. (written with variables as long m = 4).
        // Range --> [-9223372036854775808 to 9223372036854775807] and (8 bytes). 8 byte x 8 bits = 64 bits.
        // Used for very large integer values.
        // Add L at the end of the literal.
        // e.g:-
        long mobileNumber = 9876543210L;
        long employees = 8000000000L;


        System.out.println("Long Range");
        System.out.println("-----------------");

        int m = 4;
        //   using l at last bcz no. is too large.    and error ayega toh check 9223372036854775808l and  -9223372036854775809l.

        System.out.println("Example Long value: " + m);
        System.out.println("Minimum Long value: " + Long.MIN_VALUE);  // -9223372036854775808 or -2^63 (64 bits)
        System.out.println("Maximum Long value: " + Long.MAX_VALUE);  // 9223372036854775807 or 2^63 - 1

        System.out.println();

    //# 2). Decimal Numbers Datatypes :-

        // 1).Float Datatype.
        // Precision: Approximately 6–7 decimal digits.
        // Add f at the end of the value.
        // e.g:-
        float percentage = 85.5f;
        float price = 99.99f;


        float e = 123.456789f; // ~7 significant digits more than 7 so the round off significant digit.
        System.out.println("Float Examples:");
        System.out.println("------------------");
        System.out.println("Original float value: " + e);
        System.out.println("Smallest positive float: " + Float.MIN_VALUE);
        System.out.println("Largest positive float: " + Float.MAX_VALUE);
        System.out.println("Largest negative float: -" + Float.MAX_VALUE);
        System.out.println("Smallest negative float: -" + Float.MIN_VALUE);

        System.out.println();

        // 2).double Datatype.
        // More accurate than float for general floating-point calculations.
        // Precision: Approximately 15–16 decimal digits.
        // Default type for decimal literals.
        //e.g: -
        double pi = 3.14159265359;
        double charges = 45000.75;

        double f = 123.456789012345678; // ~15 significant digits more than 15 so the round off significant digit.
        System.out.println("Double Examples:");
        System.out.println("-----------------");
        System.out.println("Original double value: " + f);
        System.out.println("Smallest positive double: " + Double.MIN_VALUE);
        System.out.println("Largest positive double: " + Double.MAX_VALUE);
        System.out.println("Largest negative double: -" + Double.MAX_VALUE);
        System.out.println("Smallest negative double: -" + Double.MIN_VALUE);

        System.out.println();

    //# 3). Boolean Datatype.

        //1). True 1 or False 0 :- size --> 1 bit.
        boolean isAdult = false; // past 5 years. (14 years old).
      //  isAdult = true;    // 3 years after. (19 years old).
        //example.

        System.out.println("Boolean Datatype:");
        System.out.println("---------------------");
        boolean isJavaEasy = true; // false or true
        boolean isPassed = true; // true or false

        if (isJavaEasy && isPassed) {
            System.out.println("Learning Java");
            int j = 10084;
            char h = (char) j;
            System.out.println("To Be a Java Developer " + h + h + h + h );
        }

        System.out.println();


    //# 4). Characters --> char Datatype :- size --> 2 byte = 16 bits.
            // symbols,emojis,alphabets of english and more ....
            //Stores a single UTF-16 code unit.
        // e.g:-
        char grade = 'A';
        char symbol = '@';
        char number = '5';

        char g = 'n';
        // integer value mapped with character --> ASCII Values. and
        // typeCasting --> [(int) g]
        // g se mapped jo integer value mapped hogi vo print hogi . depends g me kya store hai.


        System.out.println("Character Ranges:");
        System.out.println("--------------------");
        System.out.println( (int) g);
        System.out.println("Minimum value: " + (int) Character.MIN_VALUE); // 0
        System.out.println("Maximum value: " + (int) Character.MAX_VALUE); // 65535

        // Range --> [0 to 65535] having subset is
        // Common ASCII examples (0-127 range). enter and backspace also a character.
        System.out.println((char) 10084);

    }
}
