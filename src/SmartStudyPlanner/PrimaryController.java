/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SmartStudyPlanner;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import java.time.LocalDate;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Alert;
import java.util.ArrayList;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.ChoiceDialog;



/**
 *
 * @author zacha
 */
public class PrimaryController 
{
    private Planner planner = new Planner();
    
    // FXML connectors
    @FXML
    private TextField taskNameField;

    @FXML
    private DatePicker deadlinePicker;

    @FXML
    private TextField hoursField;

    @FXML
    private ComboBox<String> priorityBox;

    @FXML
    private Button addTaskButton;
    
    @FXML
    private Label statusLabel;
    
    @FXML
    private ListView<String> taskListView;
    
    @FXML
    private ProgressBar progressBar;

    @FXML
    private Label progressLabel;
        
    
    @FXML
    public void initialize()
    {
        
        priorityBox.getItems().add("Low");
        priorityBox.getItems().add("Medium");
        priorityBox.getItems().add("High");
    }
    
    @FXML
    public void addTask()
    {
        if (taskNameField.getText().isEmpty() ||
            deadlinePicker.getValue()== null ||
            hoursField.getText().isEmpty() ||
            priorityBox.getValue()==null)
        {
            statusLabel.setText("Please complete all fields.");
            return;
        }
                
        String title = taskNameField.getText();
        LocalDate deadline = deadlinePicker.getValue();
        
        //prevents user from entering letters/negative numbs/zero into estimated hour
        int hours;

            try
        {
        hours = Integer.parseInt(hoursField.getText());
        }
            catch (NumberFormatException e)
        {
                statusLabel.setText("Please enter a valid number.");
                return;
        }

            if (hours <= 0)
        {
                statusLabel.setText("Hours must be greater than zero.");
                return;
        }
            
        // task priority
        int priority = 1;
        
        if (priorityBox.getValue().equals("Medium"))
        {
            priority = 2;
        }
        else if (priorityBox.getValue().equals("High"))
        {
            priority = 3;
            
        }
        // Creates/stores new task
        Task task = new Task(title, deadline, hours, priority);
        planner.addTask(task);
        
        taskListView.getItems().add(task.toString());
        
        statusLabel.setText("Task added successfully!");
        
        updateProgress();
        
        
        
    }
    
    @FXML
    public void markTaskComplete()
    {
        int index = taskListView.getSelectionModel().getSelectedIndex();
        
        if (index == -1)
        {
            statusLabel.setText("Please select a task.");
            return;
        }
        
        Task task = planner.getTasks().get(index);
        task.markComplete();
        
        taskListView.getItems().set(index, task.toString());
        
        statusLabel.setText("Task completed!");
        
        updateProgress();
        
    }
        // Updates the study progress
    public void updateProgress()
    {   
    double progress = planner.viewProgress();

    progressBar.setProgress(progress / 100);

    progressLabel.setText(progress + "% Completed");
    
    
    }
    
    
    @FXML
public void showSchedule()
{
    planner.generateSchedule();

    ArrayList<StudySession> sessions = planner.getSessions();

    String schedule = "";

    for (StudySession session : sessions)
    {
        schedule += session.getTask().getTitle()
                + " - " + session.getDuration()
                + " hours\n";
    }

    if (sessions.isEmpty())
    {
        schedule = "No study sessions available.";
    }

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Study Schedule");
    alert.setHeaderText("Generated Study Sessions");
    alert.setContentText(schedule);
    alert.showAndWait();
}

@FXML
public void addSubject()
{
    TextInputDialog dialog = new TextInputDialog();

    dialog.setTitle("Add Subject");
    dialog.setHeaderText("Enter subject information");
    dialog.setContentText("Name, Difficulty (1-5), Weekly Hours:");

    dialog.showAndWait();

    String information = dialog.getResult();

    if (information == null)
    {
        return;
    }

    String[] details = information.split(",");

    if (details.length != 3)
    {
        statusLabel.setText("Please enter all subject information.");
        return;
    }

    try
    {
        String name = details[0].trim();
        int difficulty = Integer.parseInt(details[1].trim());
        int weeklyHours = Integer.parseInt(details[2].trim());

        if (name.isEmpty() || difficulty < 1 ||
            difficulty > 5 || weeklyHours <= 0)
        {
            statusLabel.setText("Invalid subject information.");
            return;
        }

        Subject subject = new Subject(name, difficulty, weeklyHours);
        planner.addSubject(subject);

        statusLabel.setText("Subject added successfully!");
        showSubjects();
    }
    catch (NumberFormatException e)
    {
        statusLabel.setText("Please enter valid numbers.");
    }
}
    
// Displays all stored subjects
    public void showSubjects()
    {
    String subjectList = "";

    for (Subject subject : planner.getSubjects())
    {
        subjectList += subject.getName()
                + " | Difficulty: " + subject.getDifficulty()
                + " | Weekly Hours: " + subject.getweeklyHours()
                + "\n";
    }

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Subjects");
    alert.setHeaderText("Your Subjects");
    alert.setContentText(subjectList);
    alert.showAndWait();
    }
    
    @FXML
    public void showQuizzes()
    {
        ChoiceDialog<String> dialog = new ChoiceDialog<String>(
            "Multiple Choice", "Multiple Choice",
            "True or False", "Flashcards");

        dialog.setTitle("Study Quizzes");
        dialog.setHeaderText("Select a quiz type");
        dialog.setContentText("Quiz Type:");

        dialog.showAndWait();
        
        String choice = dialog.getResult();

    if (choice == null)
    {
        return;
    }

    if (choice.equals("Multiple Choice"))
    {
        showMCQuiz();
    }
    else if (choice.equals("True or False"))
    {
        showTFQuiz();
    }
    else if (choice.equals("Flashcards"))
    {
        showFlashcards();
    }
    
    
   
 
   
}
    
// Displays true/false quiz
public void showTFQuiz()
{
    boolean[] answers = {true};

    TFQuiz quiz = new TFQuiz(
        "North Macedonia is located in Europe", answers);

    ChoiceDialog<String> dialog = new ChoiceDialog<String>(
        "True", "True", "False");

    dialog.setTitle("True or False Quiz");
    dialog.setHeaderText(quiz.getTopic());
    dialog.setContentText("Select your answer:");

    dialog.showAndWait();

    String answer = dialog.getResult();

    if (answer == null)
    {
        return;
    }

    boolean selectedAnswer = answer.equals("True");

    if (selectedAnswer == quiz.getAnswers()[0])
    {
        statusLabel.setText("Correct answer!");
    }
    else
    {
        statusLabel.setText("Incorrect answer. Try again!");
    }
}
    
    
    public void showMCQuiz()
{
    String[] choices = {"4", "6", "8"};

    MCQuiz quiz = new MCQuiz("What is 2 + 2?", choices);

    ChoiceDialog<String> dialog = new ChoiceDialog<String>(
        choices[0], quiz.getChoices());

    dialog.setTitle("Multiple Choice Quiz");
    dialog.setHeaderText(quiz.getTopic());
    dialog.setContentText("Select your answer:");

    dialog.showAndWait();

    String answer = dialog.getResult();

    if (answer == null)
    {
        return;
    }

    if (answer.equals("4"))
    {
        statusLabel.setText("Correct answer!");
    }
    else
    {
        statusLabel.setText("Incorrect answer. Try again!");
    }
}
    
    // Displays flashcards
public void showFlashcards()
{
    String[] terms = {"Inheritance", "Recursion", "Encapsulation"};

    String[] definitions = {
        "Inheriting fields and methods from a parent class.",
        "A method calling itself.",
        "Protecting data by controlling access to it."
    };

    FlashcardQuiz quiz = new FlashcardQuiz(
        "Java Programming", terms, definitions);

    ChoiceDialog<String> dialog = new ChoiceDialog<String>(
        terms[0], quiz.getTerms());

    dialog.setTitle("Flashcards");
    dialog.setHeaderText(quiz.getTopic());
    dialog.setContentText("Select a term:");

    dialog.showAndWait();

    String selectedTerm = dialog.getResult();

    if (selectedTerm == null)
    {
        return;
    }

    for (int i = 0; i < terms.length; i++)
    {
        if (selectedTerm.equals(terms[i]))
        {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Flashcard");
            alert.setHeaderText(terms[i]);
            alert.setContentText(quiz.getDefinitions()[i]);
            alert.showAndWait();
        }
    }
}
    
    @FXML
public void showTasks()
{
    String taskList = "";

    for (Task task : planner.getTasks())
    {
        taskList += task.toString() + "\n";
    }

    if (taskList.isEmpty())
    {
        taskList = "No tasks available.";
    }

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Tasks");
    alert.setHeaderText("Your Study Tasks");
    alert.setContentText(taskList);
    alert.showAndWait();
}

@FXML
public void showProgress()
{
    double progress = planner.viewProgress();

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Progress");
    alert.setHeaderText("Overall Study Progress");
    alert.setContentText(progress + "% Completed");
    alert.showAndWait();
}
    
}

