/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmartStudyPlanner;

/**
 *
 * @author zacha
 */
public class FlashcardQuiz extends Quiz
{
 private String[] terms;
 private String[] definitions;
 
 //intializes flashcard quiz
 public FlashcardQuiz(String topic, String[] terms, String[] definitions)
 {
     super(topic);
     this.terms = terms;
     this.definitions = definitions;
 }
 //getters
 
  public String[] getTerms()
 {
     return terms;
 }

 public String[] getDefinitions()
 {
     return definitions;
 }
 
 //Displays terms and definitions
 @Override
 public void generateQuestions()
 {
     System.out.println("Quiz Topic: " + getTopic());
     
     for (int i = 0; i < terms.length; i++)
     {
         System.out.println(terms[i] + ": " + definitions[i]);
     }
 }
}
