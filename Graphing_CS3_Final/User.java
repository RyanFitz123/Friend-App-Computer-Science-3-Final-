package Graphing_CS3_Final;

import java.util.LinkedList;
import java.util.Random;

public class User {

    String name, password;
    int id;
    LinkedList<User> connectionList = new LinkedList<>();

    User(String name, String password){
        this.name = name;
        connectionList.add(this);

        Random r = new Random();

        id = r.nextInt(1000);

    }

    public String getName(){
        return this.name;
    }

    public LinkedList<User> getConnectionList(){
        return this.connectionList;
    }

}