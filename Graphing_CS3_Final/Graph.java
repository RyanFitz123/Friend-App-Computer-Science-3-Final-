package Graphing_CS3_Final;

import java.util.*;

public class Graph {

    ArrayList<LinkedList<User>> userList;

    Graph(){
    userList = new ArrayList<>();
    }

    public void addUser(User user) {
        userList.add(user.getConnectionList());
        System.out.println(user.getName() + " is now a user. Hello!");
    }

    public void addConnection(User user1, User user2) {
        if (checkConnection(user1, user2)){
            System.out.println("Users are already connected!");
            return;
        }

        int user_1_idx = userList.indexOf(user1.getConnectionList());
        int user_2_idx = userList.indexOf(user2.getConnectionList());

        LinkedList<User> current_List_User_1 = userList.get(user_1_idx);
        User user_2_New_Friend = userList.get(user_2_idx).get(0);
        current_List_User_1.add(user_2_New_Friend);

        LinkedList<User> current_List_User_2 = userList.get(user_2_idx);
        User user_1_New_Friend = userList.get(user_1_idx).get(0);
        current_List_User_2.add(user_1_New_Friend);

        System.out.println(user1.getName() + " is now friends with " + user2.getName() + "!");

    }

    public void removeConnection(User user1, User user2){
        if (!checkConnection(user1, user2)) return;

        user1.getConnectionList().remove(user2);
        user2.getConnectionList().remove(user1);

        System.out.println(user1.getName() + " is no longer friends with " + user2.getName() + "!");
    }

    public boolean checkConnection(User user1, User user2) {
        int user_1_idx = userList.indexOf(user1.getConnectionList());
        int user_2_idx = userList.indexOf(user2.getConnectionList());

        LinkedList<User> currentList = userList.get(user_1_idx);
        User dstNode = userList.get(user_2_idx).get(0);

        for(User user : currentList){
            if (user == dstNode){
                return true;
            }
        }
        return false;
    }

    public void print(){

        System.out.println();
        System.out.println("This is what the graph currently looks like: ");
        System.out.println();
        
        for(LinkedList<User> currentList : userList){
            for(User user : currentList){
                System.out.print(user.name + " -> ");
            }
            System.out.println();
        }
    }

}