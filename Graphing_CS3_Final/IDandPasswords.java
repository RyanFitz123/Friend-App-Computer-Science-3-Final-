package Graphing_CS3_Final;

import java.util.HashMap;

import javax.print.attribute.HashAttributeSet;

public class IDandPasswords {
    
    HashMap<String, String> loginInfo = new HashMap();

    IDandPasswords(){

        loginInfo.put("Ryan", "pass");
        loginInfo.put("Allie", "pass");
        loginInfo.put("Luna", "pass");
        loginInfo.put("Jamie", "pass");
        loginInfo.put("Melissa", "pass");

    }

    HashMap getLoginInfo(){
        return loginInfo;
    }

}
