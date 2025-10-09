import java.util.Scanner;

class Question{
    private String[] quesion = {"What is the default value of an int variable in Java?"
    , "Which keyword is used to inherit a class in Java?"
    , "Which of the following is not a primitive data type?"
    , "What does JVM stand for?"
    , "Which of these is used to handle exceptions?"
    , "Which symbol is used to comment a single line in Java?"
    , "Which method is the entry point of every Java program?"
    , "What will 10 / 4 output in Java (int division)?"
    , "Which package is imported by default in every Java program?"
    , "Which of these can be used to create an object in Java?"};

    Question(){
        System.out.println("Create new Quesion");
    }
    public String getQuesion(int qs){
        return quesion[qs];
    }
}

public class quizGame {
    public static void main(){
        Scanner scan = new Scanner(System.in);
        Question QS = new Question();
        for (int i=0; i <10 ; i++){
            System.out.println(QS.getQuesion(i));
        }
        scan.close();
    }
}
