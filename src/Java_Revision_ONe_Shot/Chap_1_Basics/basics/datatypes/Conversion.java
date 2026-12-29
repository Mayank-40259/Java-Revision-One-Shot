package Java_Revision_ONe_Shot.Chap_1_Basics.basics.datatypes;

// # Part.02 of Datatypes.
// Conversion --> a). Widening conversion.
//                b). Narrowing conversion.
// non-primitive datatypes.



public class Conversion {
    public static void main(String[] args) {

        System.out.println("Widening Conversion Example: ");  // it is also called implicit or automatic ho jati hai.
        System.out.println("-----------------------------");
        byte byteValue = 10; // 1-byte  // cup
        short shortValue = byteValue; // 2-bytes // glass
        int intValue = shortValue; // 4-bytes  // jug
        long longValue = intValue; // 8-bytes // bucket
        float floatValue = longValue; // 4-bytes // having scientific notation it keeps long 8byte value in
                                                 // with 4-byte how by 10^something using scientific notation.
        double doubleValue = floatValue; // 8-bytes // same-thing as float long conversion
        // that is called widening conversion.

        System.out.println("int: " + intValue);
        System.out.println("long: " + longValue);
        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);

        System.out.println();

        System.out.println("Narrowing Conversion Example: "); // it is also called explicit or opposite of widening conversion --> do manually
        System.out.println("--------------------------------");
        double doubleValue2 = 123.456;
        float floatValue2 = (float) doubleValue2; // Narrowing conversion from double to float
        long longValue2 = (long) floatValue2; // Narrowing conversion from float to long
       //float (decimal no. rakhta hai) --> long (integral no. ke liye rakte hain hm) are you ok with that loss. yes --> mention same as.
        int intValue2 = (int) longValue2; // Narrowing conversion from long to int




        System.out.println("double: " + doubleValue2); //8-byte //bucket
        System.out.println("float: " + floatValue2); //4-byte   // jug or mug  --> water overflow hoga.
        System.out.println("long: " + longValue2); //8-byte     // 0.5 ~ 0 hota hai and 2.7 ~ 2 from convert decimal to integral no.
        System.out.println("int: " + intValue2); //4-byte

        System.out.println();

        /*
          # 2).non-primitive Datatype :- it is also known as 1).Reference Datatypes and 2).Object Datatypes
        -->  They can represent complex data and provide methods and properties.
        -->  Unlike primitive data types, reference variables store references to objects
             rather than the actual object data.

             # Major types of non-primitive data types:- it is seen in details :- topic by topic.

             1).String, 2).Arrays, 3).Class and Objects (OOPS) , 4).Interface , 5).Enum

         */

    }

}

