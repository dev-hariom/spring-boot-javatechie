package com.devhari.config;

public class DevProcessMessage implements ProcessMessage{

    @Override
    public void printMessage() {
        System.out.println("Dev Process Message");
    }
}
