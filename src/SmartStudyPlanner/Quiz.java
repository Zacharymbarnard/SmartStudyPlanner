/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmartStudyPlanner;

/**
 *
 * @author zacha
 */
public abstract class Quiz 
{
    private String topic;
    
    //initializes quiz topic
    public Quiz(String topic)
    {
        this.topic = topic;
    }
    

    
    public String getTopic()
    {
        return topic;
    }
    
    public abstract void generateQuestions();
}
