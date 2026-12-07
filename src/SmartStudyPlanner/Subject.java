/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmartStudyPlanner;

/**
 *
 * @author zacha
 */
public class Subject {
    private String name;
    private int difficulty;
    private int weeklyHours;


public Subject(String name, int difficulty, int weeklyHours){

this.name = name;
this.difficulty = difficulty;
this.weeklyHours = weeklyHours;

        }
public String getName(){
    return name;
}
public int getDifficulty()
{
    return difficulty;
}
public int getweeklyHours(){
    return weeklyHours;
}

}
