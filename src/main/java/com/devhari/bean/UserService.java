package com.devhari.bean;

public class UserService {

    public void displayFeeds(){
        SocialMediaApp socialMediaApp = new SocialMediaApp();
        socialMediaApp.getUserFeed();
    }

    static void main(String[] args){
        UserService userService = new UserService();
        userService.displayFeeds();
    }
}
