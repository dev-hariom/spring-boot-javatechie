package com.devhari.di;

import org.springframework.stereotype.Service;


@Service
public class TikTokAppService implements SocialAppService{

    @Override
    public void getUserFeed(){
        System.out.println("load feeds from tiktok ");
    }
}
