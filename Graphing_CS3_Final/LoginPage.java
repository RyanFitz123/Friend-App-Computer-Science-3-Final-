package Graphing_CS3_Final;

import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.*;
import java.io.IOException;

public class LoginPage implements ActionListener{
    
    JFrame frame = new JFrame();
    JButton loginButton = new JButton("Login");
    JButton resetButton = new JButton("Reset");
    JButton signUpButton = new JButton("Sign Up");
    JTextField userIDField = new JTextField();
    JPasswordField userPasswordField = new JPasswordField();
    JTextField sign_Up_UserID_Field = new JTextField();
    JPasswordField sign_Up_Password_Field = new JPasswordField();
    JLabel userIDLabel = new JLabel("User ID: ");
    JLabel userPasswordLabel = new JLabel("Password: ");
    JLabel sign_Up_UserID_Label = new JLabel("User ID: ");
    JLabel sign_Up_Password_Label = new JLabel("Password: ");
    JLabel messageLabel = new JLabel();
    
    JPanel panel = new JPanel();
    BoxLayout boxlayout = new BoxLayout(panel, BoxLayout.Y_AXIS);

    ArrayList<User> listOfUsers;
    IDandPasswords IDandPass;
    Graph graph;
    
    HashMap<String, String> loginInfo = new HashMap<String, String>();

    LoginPage(IDandPasswords IDandPass, ArrayList<User> listOfUsers, Graph graph){

        this.IDandPass = IDandPass;
        this.graph = graph;

        panel.setLayout(boxlayout);
        panel.setBorder(new EmptyBorder(new Insets(100, 150, 100, 150)));
    

        loginInfo = IDandPass.getLoginInfo();
        this.listOfUsers = listOfUsers;

        userIDLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        userPasswordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sign_Up_UserID_Label.setAlignmentX(Component.CENTER_ALIGNMENT);
        sign_Up_Password_Label.setAlignmentX(Component.CENTER_ALIGNMENT);

        messageLabel.setFont(new Font(null, Font.BOLD, 15));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        userIDField.setAlignmentX(Component.CENTER_ALIGNMENT);
        userPasswordField.setAlignmentX(Component.CENTER_ALIGNMENT);

        sign_Up_UserID_Field.setAlignmentX(Component.CENTER_ALIGNMENT);
        sign_Up_Password_Field.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginButton.setFocusable(false);
        loginButton.addActionListener(this);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        resetButton.setFocusable(false);
        resetButton.addActionListener(this);
        resetButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        signUpButton.setFocusable(false);
        signUpButton.addActionListener(this);
        signUpButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(userIDLabel);
        panel.add(userIDField);
        panel.add(userPasswordLabel);
        panel.add(userPasswordField);
        panel.add(loginButton);
        panel.add(sign_Up_UserID_Label);
        panel.add(sign_Up_UserID_Field);
        panel.add(sign_Up_Password_Label);
        panel.add(sign_Up_Password_Field);
        panel.add(signUpButton);
        panel.add(resetButton);
        panel.add(messageLabel);

        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(640, 480);
        frame.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
     
        if(e.getSource() == resetButton){

            userIDField.setText("");
            userPasswordField.setText("");
            messageLabel.setText("");
            sign_Up_UserID_Field.setText("");
            sign_Up_Password_Field.setText("");

        }

        if(e.getSource() == loginButton){

            String userID = userIDField.getText().trim();
            String password = String.valueOf(userPasswordField.getPassword());
            
            if(loginInfo.containsKey(userID)){
                
                if(loginInfo.get(userID).equals(password)){
                
                    messageLabel.setForeground(Color.green);
                    messageLabel.setText("Login Successful");
                    frame.dispose();
                    try {
                        UserPage userPage = new UserPage(userID, listOfUsers, graph);
                    } catch (IOException e1) {
                        // TODO Auto-generated catch block
                        e1.printStackTrace();
                    }

                } else {

                    messageLabel.setForeground(Color.red);
                    messageLabel.setText("Incorrect Password");

                }

            } else {

                messageLabel.setForeground(Color.red);
                messageLabel.setText("Incorrect User ID");

            }

        }

        if(e.getSource() == signUpButton){

            String userID = sign_Up_UserID_Field.getText().trim();
            String password = String.valueOf(sign_Up_Password_Field.getPassword());

            if(userID.isEmpty() || password.isEmpty()){

                messageLabel.setForeground(Color.red);
                messageLabel.setText("Enter both a user ID and password");

            } else if(loginInfo.containsKey(userID)){

                messageLabel.setForeground(Color.red);
                messageLabel.setText("User ID already exists");

            } else {

                User newUser = new User(userID, password);
                listOfUsers.add(newUser);
                graph.addUser(newUser);
                loginInfo.put(userID, password);

                messageLabel.setForeground(Color.green);
                messageLabel.setText("User Successfully added!");
                sign_Up_UserID_Field.setText("");
                sign_Up_Password_Field.setText("");

                System.out.println(listOfUsers);

            }

        }

    }

}
