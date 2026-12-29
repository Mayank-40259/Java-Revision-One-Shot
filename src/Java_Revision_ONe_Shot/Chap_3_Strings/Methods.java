package Java_Revision_ONe_Shot.Chap_3_Strings;

public class Methods {

        public static void main(String[] args) {

            // ==================================
            // 1. length() - String ki length
            // ==================================
            System.out.println("length - method");
            System.out.println("-------------------");

            String s1 = "Java Developer";
            System.out.println(s1.length()); // 14

            System.out.println();

            // ==================================
            // 2. charAt() - Particular index ka character
            // ==================================
            System.out.println("charAt - Method");
            System.out.println("--------------------");

            String s2 = "Java";

            System.out.println(s2.charAt(0)); // J
            System.out.println(s2.charAt(2)); // v

            // Last character nikalne ke liye
            System.out.println(s2.charAt(s2.length() - 1)); // a

            System.out.println();

            // ==================================
            // 3. toUpperCase() - Capital letters
            // ==================================
            System.out.println("toLowerCase - Method");
            System.out.println("------------------------");

            String s3 = "java developer";
            System.out.println(s3.toUpperCase()); // JAVA DEVELOPER

            System.out.println();

            // ==================================
            // 4. toLowerCase() - Small letters
            // ==================================
            System.out.println("toLowerCase - Method");
            System.out.println("------------------------");

            String s4 = "JAVA DEVELOPER";
            System.out.println(s4.toLowerCase()); // java developer

            System.out.println();

            // ==================================
            // 5. trim() - Starting aur ending spaces remove
            // ==================================
            System.out.println("trim - Method");
            System.out.println("-----------------");

            String s5 = "   Java Developer   ";
            System.out.println(s5.trim()); // Java Developer

            System.out.println();

            // ==================================
            // 6. isEmpty() - String empty hai ya nahi
            // ==================================
            System.out.println("isEmpty - Method");
            System.out.println("---------------------");

            String s6 = "";
            System.out.println(s6.isEmpty()); // true

            System.out.println();

            // ==================================
            // 7. isBlank() - Empty ya sirf whitespace?
            // ==================================
            System.out.println("isBlank - Method");
            System.out.println("-----------------------");
            String s7 = "     ";
            String s8 = " Java ";

            System.out.println(s7.isBlank()); // true
            System.out.println(s8.isBlank()); // false


            System.out.println();

            // ==================================
            // 8. substring() - String ka particular part
            // ==================================
            System.out.println("substring - Method");
            System.out.println("-----------------------");

            String s9 = "JavaDeveloper";

            System.out.println(s9.substring(4));    // Developer
            System.out.println(s9.substring(0, 4)); // Java
            System.out.println(s9.substring(4, 9)); // Devel


            System.out.println();

            // ==================================
            // 9. replace() - Character ya word replace
            // ==================================
            System.out.println("replace - Method");
            System.out.println("---------------------");

            String s10 = "banana";

            // Character replace
            System.out.println(s10.replace('a', 'o')); // bonono

            // Word replace
            String s11 = "I love Java";

            System.out.println(s11.replace("Java", "Python"));
            // I love Python

            // Space replace
            String s12 = "Java Developer";

            System.out.println(s12.replace(" ", "_"));
            // Java_Developer


            System.out.println();

            // ==================================
            // 10. STRING IMMUTABILITY
            // ==================================
            System.out.println("10. String Immutability");
            System.out.println("----------------------");

            String s13 = "Java";

            s13.toUpperCase();

            // Original String change nahi hui
            System.out.println(s13); // Java

            // New value assign karne par
            s13 = s13.toUpperCase();

            System.out.println(s13); // JAVA

        }
}
