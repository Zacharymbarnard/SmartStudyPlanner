/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmartStudyPlanner;
import java.time.LocalDate;


/**
 *
 * @author zacha
 */
public class Task {
    private String title;
    private LocalDate deadline;
    private int estimatedHours;
    private int priority;
    private boolean completed;
    
    public Task(String title, LocalDate deadline, int estimatedHours, int priority){
        this.title = title;
        this.deadline = deadline;
        this.estimatedHours = estimatedHours;
        this.priority = priority;
        this.completed = false;
                
        


}
    public String getTitle()
    {
    return title;
    }
    
    public void markComplete() {
        this.completed = true;
    }
    public int getRemainingHours() {
        if (completed) {
            return 0;
        }
        return estimatedHours;
         
        }
    @Override
    public String toString() {
        return "Task: " + title
                + "\nDeadline: " + deadline
                +"\nEstimated Hours: "+ estimatedHours
                +"\n Priority: " + priority
                +"\nCompleted: " + completed;
                
    }
        
    }
    



