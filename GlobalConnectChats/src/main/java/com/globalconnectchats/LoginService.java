package com.globalconnectchats;

public class LoginService {
    // Returns the combined welcome message for a given user
    public static String getWelcomeMessage(User user) {
        String personal = "WELCOME " + user.getFirstName() + ", " + user.getLastName() +
                          " IT IS GREAT TO SEE YOU AGAIN.";
        String global = "WELCOME TO GLOBAL CONNECT CHATS WHERE COMMUNICATION IS OUR MAIN PRIORITY";
        return personal + "\n" + global;
    }

}