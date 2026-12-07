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

//stores subjects/tasks/study sessions
public class Planner {
    private ArrayList<Subject> subjects;
    private ArrayList<Task> tasks;
    private ArrayList<StudySession> sessions;
    
    
    //Initialization for constructor
    public Planner() 
    {
        subjects = new ArrayList<>();
        tasks = new ArrayList<>();
        sessions = new ArrayList<>();
    }
    
    //methods
    
    
    public ArrayList<Task> getTasks()
    {
    return tasks;
    }
    
    // Returns the stored subjects
public ArrayList<Subject> getSubjects()
{
    return subjects;
}
    
    //adds a subject to planner
    public void addSubject(Subject subject) {
        subjects.add(subject);
    }
    
    
    //adds a task to the planner
    public void addTask(Task task) {
        tasks.add(task);
    }
    
    // Generates study sessions for unfinished tasks
public void generateSchedule()
{
    sessions = new ArrayList<StudySession>();

    for (Task task : tasks)
    {
        if (task.getRemainingHours() > 0)
        {
            StudySession session = new StudySession(task, 2);

            session.splitSessionRecursively(
                    task.getRemainingHours(), sessions);
        }
    }
}

//Returns the generated study sessions
public ArrayList<StudySession> getSessions()
{
    return sessions;
}  

// Calculates percentage of completed tasks
public double viewProgress()
{
    int completedTasks = 0;

    for (Task task : tasks)
    {
        if (task.getRemainingHours() == 0)
        {
            completedTasks++;
        }
    }

    if (tasks.size() == 0)
    {
        return 0;
    }

    return (double) completedTasks / tasks.size() * 100;
}
    
}
