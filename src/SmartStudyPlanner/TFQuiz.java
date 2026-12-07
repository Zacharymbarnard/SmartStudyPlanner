/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmartStudyPlanner;

/**
 *
 * @author zacha
 */
public class TFQuiz extends Quiz 
{
    private boolean[] answers;
    
    //Initializes the true/false quiz
    public TFQuiz(String topic, boolean[] answers)
    {
        super(topic);
        this.answers = answers;
    }
    
    public boolean[] getAnswers()
    {
    return answers;
    }
    
    //Displays the quiz question
    @Override
    public void generateQuestions()
    {
        System.out.println("Quiz Topic: " + getTopic());
        System.out.println("True or False?");
    }
    
}
