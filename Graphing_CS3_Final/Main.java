package Graphing_CS3_Final;

import java.util.*;

import javax.swing.JFrame;

// Final Project for CS300 (Computer Science 3)
// Author: Ryan Fitzgerald

public class Main {

    public static void main(String[] args) {

        JFrame.setDefaultLookAndFeelDecorated(true);

        IDandPasswords idandPasswords = new IDandPasswords();
        
        Graph graph = new Graph();

        ArrayList<User> listOfUsers;
        listOfUsers = new ArrayList<>();

        LoginPage loginPage = new LoginPage(idandPasswords, listOfUsers, graph);

        listOfUsers.add(new User("Ryan", "pass"));
        listOfUsers.add(new User("Allie", "pass"));
        listOfUsers.add(new User("Luna", "pass"));
        listOfUsers.add(new User("Jamie", "pass"));
        listOfUsers.add(new User("Melissa", "pass"));

        System.out.println();

        graph.addUser(listOfUsers.get(0));
        graph.addUser(listOfUsers.get(1));
        graph.addUser(listOfUsers.get(2));
        graph.addUser(listOfUsers.get(3));
        graph.addUser(listOfUsers.get(4));

        System.out.println();

        graph.addConnection(listOfUsers.get(0), listOfUsers.get(1));
        graph.addConnection(listOfUsers.get(1), listOfUsers.get(2));
        graph.addConnection(listOfUsers.get(1), listOfUsers.get(4));
        graph.addConnection(listOfUsers.get(2), listOfUsers.get(3));
        graph.addConnection(listOfUsers.get(2), listOfUsers.get(4));
        graph.addConnection(listOfUsers.get(4), listOfUsers.get(0));
        graph.addConnection(listOfUsers.get(4), listOfUsers.get(2));

        System.out.println();

        graph.print();

    }

}