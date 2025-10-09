import java.util.Scanner;
class Question{
    private String[] quesion = {
            "What is the default value of an int variable in Java?",
            "Which keyword is used to inherit a class in Java?",
            "Which of the following is not a primitive data type?",
            "What does JVM stand for?",
            "Which of these is used to handle exceptions?",
            "Which symbol is used to comment a single line in Java?",
            "Which method is the entry point of every Java program?",
            "What will 10 / 4 output in Java (int division)?",
            "Which package is imported by default in every Java program?",
            "Which of these can be used to create an object in Java?"};
    Question(){
    }
    public String getQuesion(int qs){
        return quesion[qs];
    }
}
class Answers{
    private String[] answers = {
            "a","c","c","a","b","a","a","b","c","c"
    };
    public String getAnswer(int qw){
        return answers[qw];
    }
}
class Options {
    private String[] options = {
            "a) 0 b) null c) 1 d) undefined ",
            " a) implement b) inherit c) extends d) import",
            "a) int b) float c) String d) boolean",
            "a) Java Virtual Machine b) Java Verified Module c) Just Virtual Memory d) Java Variable Memory",
            "a) if-else b) try-catch c) switch d) do-while",
            "a) // b) /* c) <!--d) # ",
            "a) main() b) start()   c) init()   d) run() ",
            "a) 2.5  b) 2   c) 2.0   d) Error ",
            "a) java.io b) java.util c) java.lang d) java.math ",
            "a) malloc() b) create() c) new d) make() "
    };
    public String getOptions(int op) {
        return options[op];
    }
}

public class quizGame {
    public static void main(){
        final String RED = "\u001B[31m";
        final String GREEN = "\u001B[32m";
        final String BLUE = "\u001B[34m";
        final String YALLOW = "\u001B[33m";
        final String BOLD = "\u001B[1m";
        final String UNDERLINE = "\u001B[4m";
        final String RESET = "\u001B[0m";

        Scanner scan = new Scanner(System.in);
        Question QS = new Question();
        Options op = new Options();
        Answers qw = new Answers();
        char[] Ans = new char[10];
            System.out.println("----------------------------");
            System.out.println(BOLD + "Welcome in our Quiz game: " +RESET);
            System.out.println("----------------------------");
        for (int i=0; i <10 ; i++){
            System.out.println(YALLOW + UNDERLINE+  "Choose an Option:" + RESET);

            System.out.println( i+1 + "." +QS.getQuesion(i));
            System.out.println(op.getOptions(i));
            Ans[i] = scan.next().charAt(0);
            String c = String.valueOf(Ans[i]);
            if (c.equals(qw.getAnswer(i))){
                System.out.println(GREEN + " Good job! " + RESET);
            }else {
                System.out.println(RED + " Wrong " +RESET);
        }}
        System.out.println( BLUE + "Displaying the answers: " +RESET);
        for (int i=0; i<10; i++){
            System.out.println(i+1 + ". " + QS.getQuesion(i));
            System.out.println(op.getOptions(i));
            System.out.println( "   Answer: -> " + GREEN + qw.getAnswer(i) + RESET);
            System.out.println("    ----------------    ");
        }
        scan.close();
    }
}
















/*
//  1-a     a) 0 b) null c) 1 d) undefined
//  2-c     a) implement b) inherit c) extends d) import
//  3-c     a) int b) float c) String d) boolean
//  4-a     a) Java Virtual Machine b) Java Verified Module c) Just Virtual Memory d) Java Variable Memory
//  5-b     a) if-else b) try-catch c) switch d) do-while
//  6-a  a) // b) /* c) <!--d) #
//  7-a  a) main() b) start()   c) init()   d) run()
//  8-b     a) 2.5  b) 2   c) 2.0   d) Error
//  9-c     a) java.io b) java.util c) java.lang d) java.math
//  10-c    a) malloc() b) create() c) new d) make()


//  1-a
 */
//  2-c     a) implement b) inherit c) extends d) import
//  3-c     a) int b) float c) String d) boolean
//  4-a     a) Java Virtual Machine b) Java Verified Module c) Just Virtual Memory d) Java Variable Memory
//  5-b     a) if-else b) try-catch c) switch d) do-while
//  6-a  a) // b) /* c) <!--d) #
//  7-a  a) main() b) start()   c) init()   d) run()
//  8-b     a) 2.5  b) 2   c) 2.0   d) Error
//  9-c     a) java.io b) java.util c) java.lang d) java.math
//  10-c    a) malloc() b) create() c) new d) make()

/*
* Here’s your quiz content (10 questions)

Each question has 4 options and 1 correct answer — ready to use in your Java code.

#	Question	Options	Correct
1	What is the default value of an int variable in Java?	a) 0 b) null c) 1 d) undefined	a
2	Which keyword is used to inherit a class in Java?	a) implement b) inherit c) extends d) import	c
3	Which of the following is not a primitive data type?	a) int b) float c) String d) boolean	c
4	What does JVM stand for?	a) Java Virtual Machineb) Java Verified Module c) Just Virtual Memory d) Java Variable Memory	a
5	Which of these is used to handle exceptions?	a) if-else b) try-catch c) switch d) do-while	b
6	Which symbol is used to comment a single line in Java?	a) // b) /* c) <!-- d) #	a
7	Which method is the entry point of every Java program?	a) main() b) start() c) init() d) run()	a
8	What will 10 / 4 output in Java (int division)?	a) 2.5 b) 2 c) 2.0 d) Error	b
9	Which package is imported by default in every Java program?	a) java.io b) java.util c) java.lang d) java.math	c
10	Which of these can be used to create an object in Java?	a) malloc() b) create() c) new d) make()	c
*
1-a
2-c
3-c
4-a
5-b
6-a
7-a
8-b
9-c
10-c
 */