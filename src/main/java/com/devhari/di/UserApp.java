package com.devhari.di;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class UserApp {

    private SocialAppService service;

    public UserApp(@Qualifier("tikTokAppService") SocialAppService service){
        this.service = service;
    }

    public void loadUserFeeds(){
        service.getUserFeed();
    }
}
