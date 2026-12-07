/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmartStudyPlanner;

/**
 *
 * @author zacha
 */
 public class MCQuiz extends Quiz
    {
        private String[] choices;
        
        public MCQuiz(String topic, String[] choices)
        {
            super(topic);
            this.choices = choices;
            
            
        }
        
        //Generates multiple choice question
        @Override
        public void generateQuestions()
        {
            System.out.println("Quiz Topic:" + getTopic());
            System.out.println("Select the correct answer: ");
            
            for (String choice : choices)
            {
                System.out.println(choice);
            }
        }
        
        public String[] getChoices()
    {
        return choices;
    }
        
        
    }

    

