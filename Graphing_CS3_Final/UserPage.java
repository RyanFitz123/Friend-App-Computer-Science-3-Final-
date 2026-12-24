package Graphing_CS3_Final;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class UserPage extends JFrame implements ActionListener{

    JButton exitButton = new JButton("Exit");
    JButton printGraphButton = new JButton("Print Graph To Console");

    JFrame frame = new JFrame();

    ArrayList<User> listOfUsersToPass;
    ArrayList<String> listOfUserNames = new ArrayList<>();
    Graph graph;
    User currentUser;
    IDandPasswords idandPasswords = new IDandPasswords();
    private final Map<JButton, User> friendButtons = new HashMap<>();

    UserPage(String userID, ArrayList<User> listOfUsers, Graph graph) throws IOException{

        listOfUsersToPass = listOfUsers;
        idandPasswords = idandPasswords;
        this.graph = graph;
        for (User user : listOfUsers){
            if (user.getName().equals(userID)){
                currentUser = user;
                break;
            }
        }

        for(int i = 0; i < listOfUsersToPass.size(); i++){
            listOfUserNames.add(listOfUsersToPass.get(i).getName());
        }

        JPanel topPanel = new JPanel();
        JPanel leftPanel = new JPanel();
        JPanel centerPanel = new JPanel();
        JPanel rightPanel = new JPanel();
        JPanel bottomPanel = new JPanel();

        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.X_AXIS));

        JLabel welcomeLabel = new JLabel();
        welcomeLabel.setBounds(0, 0, 200, 35);
        welcomeLabel.setFont(new Font(null, Font.PLAIN, 25));
        welcomeLabel.setText("Hello " + userID + "! Welcome to the Friend App!");
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);
        topPanel.add(welcomeLabel);

        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel userListLabel = new JLabel("Current Users:");
        userListLabel.setBounds(0, 0, 200, 35);
        userListLabel.setFont(new Font(null, Font.PLAIN, 20));
        leftPanel.add(userListLabel);

        for(int i = 0; i < listOfUsers.size(); i++){
            User person = listOfUsers.get(i);

            if (person == currentUser) continue;

            JPanel userRow = new JPanel(new FlowLayout(FlowLayout.LEFT));

            JLabel peopleLabel = new JLabel(person.getName());
            peopleLabel.setFont(new Font(null, Font.PLAIN, 18));
            userRow.add(peopleLabel);

            String buttonText = graph.checkConnection(currentUser, person) ? "Remove Friend" : "Add Friend";
            JButton friendButton = new JButton(buttonText);
            friendButton.addActionListener(this);
            friendButtons.put(friendButton, person);
            userRow.add(friendButton);

            leftPanel.add(userRow);

        }

        JScrollPane userScrollPane = new JScrollPane(leftPanel);
        userScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        userScrollPane.setPreferredSize((new Dimension(300, 750)));
        userScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        centerPanel.setLayout(new BorderLayout());

        rightPanel.setLayout(new BorderLayout());

        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.X_AXIS));

        printGraphButton.setFocusable(false);
        printGraphButton.addActionListener(this);
        printGraphButton.setAlignmentY(Component.BOTTOM_ALIGNMENT);
        bottomPanel.add(printGraphButton);

        exitButton.setFocusable(false);
        exitButton.addActionListener(this);
        exitButton.setAlignmentY(Component.BOTTOM_ALIGNMENT);
        bottomPanel.add(exitButton);

        BufferedImage sunfish = ImageIO.read(UserPage.class.getResource("/Graphing_CS3_Final/sunfish.jpg"));
        BufferedImage sunfishResize = new BufferedImage(sunfish.getWidth() / 5, sunfish.getHeight() / 5, sunfish.getType());
        Graphics graphic = sunfishResize.getGraphics();
        graphic.drawImage(sunfish, 0, 0, sunfishResize.getWidth(), sunfishResize.getHeight(), null);
        graphic.dispose();
        JLabel sunfishLabel = new JLabel(new ImageIcon(sunfishResize));
        sunfishLabel.setAlignmentY(Component.BOTTOM_ALIGNMENT);
        bottomPanel.add(Box.createHorizontalGlue());
        bottomPanel.add(sunfishLabel);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(userScrollPane, BorderLayout.WEST);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(rightPanel, BorderLayout.EAST);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1280, 720);
        frame.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource() == exitButton){

            LoginPage loginPage = new LoginPage(idandPasswords, listOfUsersToPass, graph);
            frame.dispose();

        }

        if(e.getSource() == printGraphButton){

            graph.print();

        }

        JButton clickedButton = (JButton) e.getSource();
        User selectedUser = friendButtons.get(clickedButton);
        if (selectedUser != null){
            if (clickedButton.getText().equals("Add Friend")){
                graph.addConnection(currentUser, selectedUser);
                clickedButton.setText("Remove Friend");
            } else {
                graph.removeConnection(currentUser, selectedUser);
                clickedButton.setText("Add Friend");
            }
        }
    }

}
