package Java_Revision_ONe_Shot.Chap_1_Basics.basics.introduction;

//use engineering digest one shot java notes.

// 1). Introduction to Java Programming :-
//--> java ke ander sab kuch class ke ander hi hota hai.

//--> Java is an object-oriented programming language and it is platform independent.
//--> it is scalable and provide security and having strong enterprise backend.
//--> it is developed by sunshine company,oracle and discovered by James Gosling.


//JDK,JVM,JRE :- JDK -> the tools and development kit keeps by JDK to run java programs.
//              JRE -> runtime provides to run java application on os all three. macOs, windows, Linux.
//              JVM -> Java virtual machine is the actual engine to run java programs on platform(OS).

//example. how a java code run
//                Compilation    (Platform independent)         (platform dependent).
//  Text.java -------------------> Text.class  ------------------> (0's & 1's)Binary no's to read by computer or machine.
//  code of Java   javac(compiler)     bytecode     JVM(asCompiler)  machine code




//Package write and create in IntelliJ idea as --> reverse of your domain like. ok.com write as --> com.ok
//Package as Folders, and package import in java in further of the coding files.

// Intellij idea --> it is an ide to write our code in it. and also known as CodeEditor.
// eg. VisualCODE -> VsCode,Eclipse ...etc.

public class Hello {  // class name Hello.
    // Public -> access Modifier --> acess from outside the class.

    public static void main(String[] args){

//        static --> access inside the class. with method
//        void --> retun not any thing. empty or null value.
//        main --> it is the method used as main inside the class that detects by JVM ki chalana kya hai starting kahan se karein.

        System.out.println("Hello World");

        // SOut --> print anything on console as output terminal to use it.
//  out --> instance of a class to play with console.
//        println --> method hai  jo ki print karta hai ek line jo ap likhoge inside it with next or new line .
//        inside sout("") --> Hello World as string printed in it.
//        ; --> semicolon in Java the end of the statement.

    }

}
