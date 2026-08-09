package advance_java.quiz_app;

import java.util.Objects;
import java.util.Scanner;

public class QuestionService{
    String[] options = new String[]{"1. C#", "2. JavaScript", "3. Java", "4. Go Lang"};
    Question[] question = new Question[5];
    Question[] questionBank = {new Question(1, "Which lang supports SpringBoot?", options, "3", 1), new Question(2, "Which lang supports NodeJS?", options, "2", 1), new Question(3, "Which lang supports DotNet?", options, "1", 1), new Question(4, "Which lang supports React?", options, "2", 1), new Question(5, "Which lang supports Flutter?", options, "4", 1)};
    String[] selection = new String[5];

    public void setQuestion(){
        for(int i = 0; i < question.length; i++){
            question[i] = questionBank[i];
        }
    }
    public void playQuiz(){
        System.out.printf("There are total %d question, choose the correct options (1,2,3,4)\n", question.length);
        setQuestion();
        for(int i = 0; i < question.length; i++){
            System.out.println((i + 1) + " " + question[i].getQuestion());
            System.out.println("Type your answer");
            for(String op : question[i].getOptions()){
                System.out.println(op);
            }
            System.out.println();
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
        }
    }
    public void showScore(){
        int score = 0;
        for(int i = 0; i < questionBank.length; i++){
            boolean result = Objects.equals(questionBank[i].getAnswer(), selection[i]);
            if(result) score++;
        }
        System.out.println("Your total score is " + score);

    }
}
