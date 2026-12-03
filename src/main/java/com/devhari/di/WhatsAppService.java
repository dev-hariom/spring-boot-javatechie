package com.devhari.di;

import org.springframework.stereotype.Service;

@Service
public class WhatsAppService implements SocialAppService {


    @Override
    public void getUserFeed() {
        System.out.println("load feeds from whatsapp ");
    }
}
