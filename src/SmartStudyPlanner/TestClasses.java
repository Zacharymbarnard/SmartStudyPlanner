/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmartStudyPlanner;

import java.time.LocalDate;
import java.util.ArrayList;

public class TestClasses {

public static void main(String[] args) {

// Test the Subject class
Subject math = new Subject("Calculus", 4, 6);

System.out.println(math.getName());
System.out.println(math.getDifficulty());
System.out.println(math.getweeklyHours());

// Test the Task class
Task homework = new Task(
"Math Homework",
LocalDate.of(2026, 11, 5),
3,
2
);

System.out.println(homework);
System.out.println("Remaining hours: "
+ homework.getRemainingHours());

// Mark the task complete
homework.markComplete();

//Displays remaining hours after completing task
System.out.println("Remaining hours after completion: "
+ homework.getRemainingHours());

//Creates task that requires 5 hours of study
Task assignment = new Task("Math Homework", 
LocalDate.of(2026, 12, 9), 5, 2);

//Creates a ArrayList to store study sessions
StudySession session = new StudySession(assignment, 2);

//Uses recursion to divide the task into smaller study sessions
ArrayList<StudySession> sessions = new ArrayList<StudySession>();

session.splitSessionRecursively(
        assignment.getRemainingHours(), sessions);

System.out.println(sessions.size());

for (StudySession s : sessions)
{
    System.out.println(s.getDuration());
}

// Creates a Planner object
Planner planner = new Planner();

// Creates two tasks
Task mathTask = new Task("Math", 
        LocalDate.of(2026, 12, 9), 5, 2);

Task englishTask = new Task("English", 
        LocalDate.of(2026, 12, 10), 3, 1);

// Adds tasks to the planner
planner.addTask(mathTask);
planner.addTask(englishTask);

// Generates the study schedule
planner.generateSchedule();

// Displays the generated session durations
for (StudySession s : planner.getSessions())
{
    System.out.println(s.getDuration());
}

// Displays progress before completing a task
System.out.println("Progress: " + planner.viewProgress() + "%");

// Marks the math task as complete
mathTask.markComplete();

// Displays updated progress
System.out.println("Progress: " + planner.viewProgress() + "%");

// Marks the English task as complete
englishTask.markComplete();

// Displays final progress
System.out.println("Progress: " + planner.viewProgress() + "%");



String[] choices = {"A. 4", "B. 6", "C. 8"};

//Creates a multiple choice quiz

MCQuiz mcQuiz = new MCQuiz("What is 2+2", choices);

mcQuiz.generateQuestions();

boolean[] answers = {true};

TFQuiz tfQuiz = new TFQuiz("is red a color", answers);

tfQuiz.generateQuestions();

// Testflashcard quiz
String[] terms = {"Inheritance", "Recursion"};

String[] definitions = {
    "Inheriting class members",
    "A method calling itself"
};

FlashcardQuiz flashcardQuiz = new FlashcardQuiz(
    "Java", terms, definitions);

flashcardQuiz.generateQuestions();
}



}
