/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmartStudyPlanner;
import java.util.ArrayList;

/**
 *
 * @author zacha
 */
public class StudySession 
{
    private Task task;
    private int duration;
    
    

public StudySession(Task task, int duration)
{
    this.task = task;
    this.duration = duration;

}

public Task getTask()
{
    return task;
}
public int getDuration()
{
    return duration;
}

public void splitSessionRecursively(int remainingHours,
        ArrayList<StudySession> sessions)
{
    if (remainingHours > 0)
    {
        if (remainingHours >= 2)
        {
            sessions.add(new StudySession(task, 2));
            splitSessionRecursively(remainingHours - 2, sessions);
        }
        else
        {
            sessions.add(new StudySession(task, 1));
            splitSessionRecursively(remainingHours - 1, sessions);
        }
    }
}


}