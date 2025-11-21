 import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import java.awt.Font;
import java.awt.Color;

public class TeacherGUI //implements ActionListener
{
    private JFrame frame;
    
    private JPanel mainPanel,lecturerPanel,tutorPanel;

    private JButton lecturerButton, tutorButton,addButtonL,clearButtonL,displayButtonL,gradeButton,addButtonT,clearButtonT,displayButtonT,removeButton,
            returnButton,returnButtonT, setSalaryButton;

    private JLabel lblChooseRole,lbl1Title, lbl2Title, lblTeacherName, lblTeacherID, lblAddress, lblWorkingType,lblWorkingHours, lblYearsOfExperience,lblEmploymentStatus,
            lblDepartment,lblTeacherName1, lblTeacherID1, lblAddress1, lblYearsOfExperience1, lblWorkingType1, lblWorkingHours1,lblEmploymentStatus1, lblGradedScore,
            lblSpecialization, lblAcademicQualifications, lblPerformanceIndex, lblSalary, lblJoiningDate, lblJoiningDate1;

    private JTextField txtTeacherName, txtTeacherID, txtWorkingType, txtDepartment,txtWorkingHours,txtWorkingHours1, txtTeacherName1, txtTeacherID1, txtWorkingType1,txtGradedScore,
            txtSpecialization, txtSalary, txtYearsOfExperience; 
            
    private JTextArea txtAddress, txtAddress1,txtAcademicQualifications;
    
    private JComboBox joiningDateComboBox, joiningMonthCombo, joiningDayCombo,employmentStatusComboBox,
            joiningDate1ComboBox, joiningMonth1Combo, joiningDay1Combo,performanceIndexComboBox,employmentStatus1ComboBox;
    
    private Teacher teacher;
    private int teacherID,working_hours,performanceIndex, gradedScore, yearsOfExperience, joiningYear; 
    private String teacherName, address, workingType, employment_Status, specialization, academic_qualifications, department;
    private double salary;
    private boolean isCertified;
    ArrayList<Teacher>teacherRecord = new ArrayList<>();
    
    private Lecturer LecturerFields()
    {
        try {
            // Extract data from the fields
            teacherName = txtTeacherName.getText();
            address = txtAddress.getText();
            workingType = txtWorkingType.getText();
            department = txtDepartment.getText();
            employment_Status = (String) employmentStatusComboBox.getSelectedItem();
            teacherID = Integer.parseInt(txtTeacherID.getText());
            yearsOfExperience = Integer.parseInt(txtYearsOfExperience.getText());
            working_hours = Integer.parseInt(txtWorkingHours.getText());
            gradedScore = Integer.parseInt(txtGradedScore.getText());
            joiningYear = (int) joiningDateComboBox.getSelectedItem();

            checkString(teacherName);
            checkString(address);
            checkString(workingType);
            checkString(department);
            checkString(employment_Status);
            checkInt(teacherID);
            checkInt(working_hours);
            checkInt(gradedScore);
            checkInt(joiningYear);
            checkInt(yearsOfExperience);
     
            Lecturer lecturer = new Lecturer(teacherID,teacherName,address,workingType,employment_Status,department,yearsOfExperience,working_hours);
            return lecturer;
        } 
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter valid values.", "Error", JOptionPane.ERROR_MESSAGE);
        }
        catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }
    
    private Tutor TutorFields()
    {
        try {
            // Extract and validate the data from the form
            teacherName = txtTeacherName1.getText();
            address = txtAddress1.getText();
            workingType = txtWorkingType1.getText();
            employment_Status = (String) employmentStatus1ComboBox.getSelectedItem();
            specialization = txtSpecialization.getText();
            teacherID = Integer.parseInt(txtTeacherID1.getText()); 
            working_hours = Integer.parseInt(txtWorkingHours1.getText());
            joiningYear = (int) joiningDate1ComboBox.getSelectedItem();
            performanceIndex = (int) performanceIndexComboBox.getSelectedItem();
            salary = Double.parseDouble(txtSalary.getText());
            academic_qualifications= txtAcademicQualifications.getText();

    
            // Validate the data
            checkString(teacherName);
            checkString(address);
            checkString(workingType);
            checkString(employment_Status);
            checkString(academic_qualifications);
            checkInt(teacherID); 
            checkInt(working_hours);
            checkInt(joiningYear);
            checkInt(performanceIndex);
    
            Tutor tutor = new Tutor(teacherID,teacherName,address,workingType,employment_Status,salary,specialization,academic_qualifications,performanceIndex,working_hours);
    
            return tutor;
        } 
        catch (NumberFormatException e) {
            // Handle NumberFormatException for invalid input
            JOptionPane.showMessageDialog(null, "Please enter valid numerical values.", "Error", JOptionPane.ERROR_MESSAGE);
        }
        catch (IllegalArgumentException e) {
            // Handle validation errors to stop emplty fields
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    
        return null;
    }
    
    private void clearLecturer()
    {
        txtTeacherID.setText("");
        txtTeacherName.setText("");
        txtAddress.setText("");
        txtWorkingType.setText("");
        txtWorkingHours.setText("");
        txtDepartment.setText("");
        txtGradedScore.setText("");
    }
    
    private void clearTutor()
    {
        txtTeacherID1.setText("");
        txtTeacherName1.setText("");
        txtAddress1.setText("");
        txtWorkingType1.setText("");
        txtWorkingHours1.setText("");
        txtSpecialization.setText("");
        txtAcademicQualifications.setText("");
        txtSalary.setText("");
    }
    
    public void checkInt(int value)
    {
        if(value <= 0) {
            throw new IllegalArgumentException("Positive integer only");
        }
    }
    
    public void checkString(String value)
    {
        if(value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Fill out given data");
        }
    }

    public TeacherGUI()
    {
        frame = new JFrame("");

        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setSize(700, 600);

        lecturerPanel = new JPanel();
        lecturerPanel.setLayout(null);
        lecturerPanel.setSize(700, 600);
        lecturerPanel.setVisible(false);

        tutorPanel = new JPanel();
        tutorPanel.setLayout(null);
        tutorPanel.setSize(700, 600);
        tutorPanel.setVisible(false);

        lblChooseRole = new JLabel("Choose a role:");
        lblChooseRole.setBounds(220, 10, 200, 30);

        lecturerButton = new JButton("Lecturer");
        lecturerButton.setBounds(200, 50, 100, 30);
        lecturerButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                mainPanel.setVisible(false);
                lecturerPanel.setVisible(true);
                tutorPanel.setVisible(false);
            }
        });

        tutorButton = new JButton("Tutor");
        tutorButton.setBounds(320, 50, 100, 30);
        tutorButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                mainPanel.setVisible(false);
                tutorPanel.setVisible(true);
                lecturerPanel.setVisible(false);
            }
        });

        mainPanel.add(lblChooseRole);
        mainPanel.add(lecturerButton);
        mainPanel.add(tutorButton);

        // Lecturer Panel setup
        lbl1Title = new JLabel("Lecturer");
        lbl1Title.setBounds(250, 20, 100, 30);

        lblTeacherName = new JLabel("Teacher Name:");
        lblTeacherName.setBounds(30, 80, 100, 20);
        txtTeacherName = new JTextField();
        txtTeacherName.setBounds(130, 80, 140, 20);

        lblTeacherID = new JLabel("Teacher ID:");
        lblTeacherID.setBounds(370, 80, 70, 20);
        txtTeacherID = new JTextField();
        txtTeacherID.setBounds(465, 80, 60, 20);

        lblAddress = new JLabel("Address:");
        lblAddress.setBounds(30, 130, 70, 20);
        txtAddress = new JTextArea();
        txtAddress.setBounds(130, 130, 200, 40);
        
        lblEmploymentStatus = new JLabel("Employment Status:");
        lblEmploymentStatus.setBounds(370, 130, 140, 20);
        employmentStatusComboBox = new JComboBox();
        String[] status = {"Permanent","Temporary"};
        employmentStatusComboBox = new JComboBox<>(status);
        employmentStatusComboBox.setBounds(500, 130, 100, 20);

        lblJoiningDate = new JLabel("Joining Date:");
        lblJoiningDate.setBounds(30, 200, 100, 20);

        joiningDateComboBox = new JComboBox<>();
        for (int i = 2000; i <= 2023; i++)
        {
            joiningDateComboBox.addItem(i);
        }
        joiningDateComboBox.setBounds(140, 200, 80, 20);

        String[] month = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        joiningMonthCombo = new JComboBox<>(month);
        joiningMonthCombo.setBounds(230, 200, 80, 20);

        joiningDayCombo = new JComboBox<>();
        for (int i = 1; i <= 31; i++)
        {
            joiningDayCombo.addItem(i);
        }
        joiningDayCombo.setBounds(320, 200, 79, 20);

        lblWorkingType = new JLabel("Working Type:");
        lblWorkingType.setBounds(30, 240, 100, 20);
        txtWorkingType = new JTextField();
        txtWorkingType.setBounds(130, 240, 100, 20);
        
        lblWorkingHours = new JLabel("Working Hours:");
        lblWorkingHours.setBounds(350, 240, 100, 20);
        txtWorkingHours=  new JTextField();
        txtWorkingHours.setBounds(445,240,80,20);

        lblYearsOfExperience = new JLabel("Years Of Experience:");
        lblYearsOfExperience.setBounds(30, 290, 130, 20);
        txtYearsOfExperience = new JTextField();
        txtYearsOfExperience.setBounds(170, 290, 80, 20);

        lblDepartment = new JLabel("Department:");
        lblDepartment.setBounds(350, 290, 100, 20);
        txtDepartment = new JTextField();
        txtDepartment.setBounds(435, 290, 160, 20);

        lblGradedScore = new JLabel("Graded Score:");
        lblGradedScore.setBounds(30, 340, 100, 20);
        txtGradedScore = new JTextField();
        txtGradedScore.setBounds(130, 340, 100, 20);

        addButtonL = new JButton("Add Lecturer");
        addButtonL.setBounds(30, 380, 150, 20);
        addButtonL.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                Lecturer lecturer = LecturerFields();
        
                if (lecturer != null) {
                    boolean isDuplicate = false;
                    
                    for (Teacher existingTeacher : teacherRecord)
                    {
                        if (existingTeacher.getTeacherID() == lecturer.getTeacherID()) {
                            isDuplicate = true;
                            break;
                        }
                    }
        
                    if (!isDuplicate) {
                        teacherRecord.add(lecturer);
                        JOptionPane.showMessageDialog(null, "Lecturer added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "Teacher ID already exists! Cannot add Lecturer.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to add Lecturer. Please check the input data.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        gradeButton = new JButton("Grade Assignment");
        gradeButton.setBounds(200, 380, 150, 20);
        gradeButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                try {
                    String teacherIDStr = JOptionPane.showInputDialog(null, "Enter Teacher ID:", "Embed dialog", JOptionPane.PLAIN_MESSAGE);
                    int teacherID = Integer.parseInt(teacherIDStr);
                    
                    Lecturer lecturer = LecturerFields();
                    for (Teacher teacher : teacherRecord)
                    {
                        if (teacher instanceof Lecturer &&teacher.getTeacherID() == teacherID) {
                            lecturer = (Lecturer) teacher;
                            if (lecturer != null) {
                        
                                String gradedScoreStr = JOptionPane.showInputDialog(null, "Enter Graded Score:", "Embed dialog", JOptionPane.PLAIN_MESSAGE);
                                int gradedScore = Integer.parseInt(gradedScoreStr);
                
                                String department = JOptionPane.showInputDialog(null, "Enter Department:", "Embed dialog", JOptionPane.PLAIN_MESSAGE);
                
                                String yearsOfExperienceStr = JOptionPane.showInputDialog(null, "Enter Years of Experience:", "Embed dialog", JOptionPane.PLAIN_MESSAGE);
                                int yearsOfExperience = Integer.parseInt(yearsOfExperienceStr);
                                
                                lecturer.setGradedScore(gradedScore);
                                lecturer.gradeAssignment(yearsOfExperience, department, gradedScore);
                                JOptionPane.showMessageDialog(null, "Assignment graded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                                break;
                            } 
                        } else {
                            JOptionPane.showMessageDialog(null, "Error: Lecturer with ID " + teacherID + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
        
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid number format. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        displayButtonL = new JButton("Display");
        displayButtonL.setBounds(30, 420, 100, 20);
        displayButtonL.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae) 
            {
                Lecturer lecturer = LecturerFields();
        
                for (Teacher teacher : teacherRecord)
                {
                    if (teacher instanceof Lecturer) {
                        lecturer = (Lecturer) teacher;
                        break;
                    }
                }
        
                if (lecturer != null) {
                    if (lecturer.getHasGraded()) {
                        lecturer.display();
                        JOptionPane.showMessageDialog(null, "Tutor information displayed.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        lecturer.display();
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Error", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        clearButtonL = new JButton("Clear");
        clearButtonL.setBounds(160, 420, 100, 20);
        clearButtonL.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                if(e.getActionCommand().equals("Clear")) {
                    clearLecturer();
                }
            }
        });
        
        returnButton = new JButton("Return");
        returnButton.setBounds(290, 420, 100, 20); 
        returnButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                mainPanel.setVisible(true);
                tutorPanel.setVisible(false);
                lecturerPanel.setVisible(false);
            }
        });

        lecturerPanel.add(lbl1Title);
        lecturerPanel.add(lblTeacherName);
        lecturerPanel.add(txtTeacherName);
        
        lecturerPanel.add(lblTeacherID);
        lecturerPanel.add(txtTeacherID);
        
        lecturerPanel.add(lblAddress);
        lecturerPanel.add(txtAddress);
        
        lecturerPanel.add(lblEmploymentStatus);
        lecturerPanel.add(employmentStatusComboBox);
        
        lecturerPanel.add(lblJoiningDate);
        lecturerPanel.add(joiningDateComboBox);
        lecturerPanel.add(joiningMonthCombo);
        lecturerPanel.add(joiningDayCombo);
        
        lecturerPanel.add(lblWorkingType);
        lecturerPanel.add(txtWorkingType);
        
        lecturerPanel.add(lblWorkingHours);
        lecturerPanel.add(txtWorkingHours);
        
        lecturerPanel.add(lblYearsOfExperience);
        lecturerPanel.add(txtYearsOfExperience);
        
        lecturerPanel.add(lblDepartment);
        lecturerPanel.add(txtDepartment);
        
        lecturerPanel.add(lblGradedScore);
        lecturerPanel.add(txtGradedScore);
        
        lecturerPanel.add(addButtonL);
        lecturerPanel.add(displayButtonL);
        lecturerPanel.add(clearButtonL);
        lecturerPanel.add(gradeButton);
        lecturerPanel.add(returnButton);

        // Tutor Panel setup
        lbl2Title = new JLabel("Tutor");
        lbl2Title.setBounds(250, 20, 100, 30);

        lblTeacherName1 = new JLabel("Teacher Name:");
        lblTeacherName1.setBounds(30, 80, 100, 20);
        txtTeacherName1 = new JTextField();
        txtTeacherName1.setBounds(130, 80, 140, 20);

        lblTeacherID1 = new JLabel("Teacher ID:");
        lblTeacherID1.setBounds(370, 80, 70, 20);
        txtTeacherID1 = new JTextField();
        txtTeacherID1.setBounds(465, 80, 60, 20);

        lblAddress1 = new JLabel("Address:");
        lblAddress1.setBounds(30, 130, 70, 20);
        txtAddress1 = new JTextArea();
        txtAddress1.setBounds(130, 130, 200, 40);
        
        lblEmploymentStatus1 = new JLabel("Employment Status:");
        lblEmploymentStatus1.setBounds(370, 130, 140, 20);
        employmentStatus1ComboBox = new JComboBox();
        String[] status1 = {"Permanent","Temporary"};
        employmentStatus1ComboBox = new JComboBox<>(status1);
        employmentStatus1ComboBox.setBounds(500, 130, 100, 20);

        lblJoiningDate1 = new JLabel("Joining Date:");
        lblJoiningDate1.setBounds(30, 200, 100, 20);

        joiningDate1ComboBox = new JComboBox<>();
        for (int i = 2000; i <= 2024; i++)
        {
            joiningDate1ComboBox.addItem(i);
        }
        joiningDate1ComboBox.setBounds(140, 200, 80, 20);

        joiningMonth1Combo = new JComboBox<>(month);
        joiningMonth1Combo.setBounds(230, 200, 80, 20);

        joiningDay1Combo = new JComboBox<>();
        for (int i = 1; i <= 31; i++)
        {
            joiningDay1Combo.addItem(i);
        }
        joiningDay1Combo.setBounds(320, 200, 79, 20);

        lblWorkingType1 = new JLabel("Working Type:");
        lblWorkingType1.setBounds(30, 240, 100, 20);
        txtWorkingType1 = new JTextField();
        txtWorkingType1.setBounds(130, 240, 100, 20);

        lblWorkingHours1 = new JLabel("Working Hours:");
        lblWorkingHours1.setBounds(300, 240, 100, 20);
        txtWorkingHours1=  new JTextField();
        txtWorkingHours1.setBounds(405,240,80,20);
        
        lblSpecialization = new JLabel("Specialization:");
        lblSpecialization.setBounds(30, 290, 100, 20);
        txtSpecialization = new JTextField();
        txtSpecialization.setBounds(135, 290, 160, 20);
        
        lblAcademicQualifications = new JLabel("Academic Qualifications:");
        lblAcademicQualifications.setBounds(300, 290, 160, 20);
        txtAcademicQualifications = new JTextArea();
        txtAcademicQualifications.setBounds(445, 290, 140, 30);
        
        lblPerformanceIndex = new JLabel("Performance Index:");
        lblPerformanceIndex.setBounds(30, 340, 140, 20);
        performanceIndexComboBox = new JComboBox<>();
        for (int i = 1; i <= 10; i++)
        {
            performanceIndexComboBox.addItem(i);
        }
        performanceIndexComboBox.setBounds(320, 200, 79, 20);
        performanceIndexComboBox.setBounds(170, 340, 100, 20);
        
        lblSalary = new JLabel("Salary:");
        lblSalary.setBounds(300, 340, 100, 20);
        txtSalary = new JTextField();
        txtSalary.setBounds(405, 340, 100, 20);
        
        setSalaryButton = new JButton("Set Salary");
        setSalaryButton.setBounds(220, 390, 170, 20);
        setSalaryButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                try {
                    
                    String teacherIDStr = JOptionPane.showInputDialog(null, "Enter Teacher ID:", "Set Salary", JOptionPane.PLAIN_MESSAGE);
                    int teacherID = Integer.parseInt(teacherIDStr);

                    Tutor tutor = TutorFields();
                    for (Teacher teacher : teacherRecord)
                    {
                        if (teacher instanceof Tutor && teacher.getTeacherID() == teacherID) {
                            tutor = (Tutor) teacher;
                            break; // Exit loop once found
                        }
                    }

                    if (tutor != null) {
                        String salaryStr = JOptionPane.showInputDialog(null, "Enter salary:", "Set Salary", JOptionPane.PLAIN_MESSAGE);
                        double salary = Double.parseDouble(salaryStr);

                        String performanceIndexStr = JOptionPane.showInputDialog(null, "Enter Performance Index:", "Set Salary", JOptionPane.PLAIN_MESSAGE);
                        int newPerformanceIndex = Integer.parseInt(performanceIndexStr);

                        tutor.setSalary(salary, newPerformanceIndex);
                        JOptionPane.showMessageDialog(null, "Salary set successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        
                        JOptionPane.showMessageDialog(null, "Error: Tutor with ID " + teacherID + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception e) {
                    
                    JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        addButtonT = new JButton("Add a Tutor");
        addButtonT.setBounds(30, 390, 170, 20);
        addButtonT.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                Tutor tutor = TutorFields();
                
                if (tutor != null) {
                    boolean isDuplicate = false;
                    for (Teacher existingTeacher : teacherRecord)
                    {
                        if (existingTeacher.getTeacherID() == tutor.getTeacherID()) {
                            isDuplicate = true;
                            break;
                        }
                    }
                    
                    if (!isDuplicate) {
                        teacherRecord.add(tutor);
                        JOptionPane.showMessageDialog(frame, "Tutor added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Teacher ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to add tutor. Please check the input data.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        removeButton = new JButton("Remove Tutor");
        removeButton.setBounds(400, 390, 160, 20);
        removeButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                Tutor tutor = TutorFields();
                String teacherIDStr = JOptionPane.showInputDialog(null, "Enter Teacher ID to remove:", "Remove Tutor", JOptionPane.PLAIN_MESSAGE);
                int teacherID = Integer.parseInt(teacherIDStr);

                for (Teacher teacher : teacherRecord)
                {
                    if (teacher instanceof Tutor && teacher.getTeacherID() == teacherID) {
                        tutor = (Tutor) teacher;
                        break;
                    }
                }

                if (tutor != null) {
                    if (!tutor.getIsCertified()) {
                        
                        teacherRecord.remove(tutor); 
                        clearTutor(); 
                        JOptionPane.showMessageDialog(null, "Tutor with ID " + teacherID + " has been removed.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "Cannot remove Tutor with ID " + teacherID + ". Tutor is certified.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Error: Tutor with ID " + teacherID + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        Tutor tutor = new Tutor(teacherID,teacherName,address,workingType,employment_Status,salary,specialization,academic_qualifications,performanceIndex,working_hours);
        displayButtonT = new JButton("Display");
        displayButtonT.setBounds(30, 440, 100, 20);
        displayButtonT.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                Tutor tutor = TutorFields();
        
                for (Teacher teacher : teacherRecord)
                {
                    if (teacher instanceof Tutor) {
                        tutor = (Tutor) teacher;
                        break;
                    }
                }
        
                if (tutor != null) {
                    if (tutor.getIsCertified()) {
                        tutor.display();
                        JOptionPane.showMessageDialog(null, "Tutor information displayed.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        tutor.display();
                    }
                } 
            }
        });
        
        clearButtonT = new JButton("Clear");
        clearButtonT.setBounds(160, 440, 100, 20);
        clearButtonT.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                if(e.getActionCommand().equals("Clear")) {
                    clearTutor();
                }
            }
        });
        
        returnButtonT = new JButton("Return");
        returnButtonT.setBounds(290, 440, 100, 20);
        returnButtonT.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae)
            {
                mainPanel.setVisible(true);
                tutorPanel.setVisible(false);
                lecturerPanel.setVisible(false);
            }
        });
        
        tutorPanel.add(lbl2Title);
        
        tutorPanel.add(lblTeacherName1);
        tutorPanel.add(txtTeacherName1);
        
        tutorPanel.add(lblTeacherID1);
        tutorPanel.add(txtTeacherID1);
        
        tutorPanel.add(lblAddress1);
        tutorPanel.add(txtAddress1);
        
        tutorPanel.add(lblEmploymentStatus1);
        tutorPanel.add(employmentStatus1ComboBox);
        
        tutorPanel.add(lblJoiningDate1);
        tutorPanel.add(joiningDate1ComboBox);
        tutorPanel.add(joiningMonth1Combo);
        tutorPanel.add(joiningDay1Combo);
        
        tutorPanel.add(lblWorkingType1);
        tutorPanel.add(txtWorkingType1);
        
        tutorPanel.add(lblWorkingHours1);
        tutorPanel.add(txtWorkingHours1);
        
        tutorPanel.add(lblSpecialization);
        tutorPanel.add(txtSpecialization);
        
        tutorPanel.add(lblSalary);
        tutorPanel.add(txtSalary);
        
        tutorPanel.add(lblPerformanceIndex);
        tutorPanel.add(performanceIndexComboBox);
        
        tutorPanel.add(lblAcademicQualifications);
        tutorPanel.add(txtAcademicQualifications);
        
        tutorPanel.add(setSalaryButton);
        tutorPanel.add(displayButtonT);
        tutorPanel.add(clearButtonT);
        tutorPanel.add(removeButton);
        tutorPanel.add(addButtonT);
        tutorPanel.add(returnButtonT);
        
        frame.add(mainPanel);
        frame.add(lecturerPanel);
        frame.add(tutorPanel);
        
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setSize(700, 600);
        
        lblChooseRole.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lbl1Title.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lbl2Title.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        tutorPanel.setBackground(Color.decode("#f2e8d3"));
        lecturerPanel.setBackground(Color.decode("#f2e8d3"));
        mainPanel.setBackground(Color.decode("#e3e3e3"));       
    }

    public static void main(String[] args)
    {
        new TeacherGUI();
    }
}

