package com.devhari.config;

public class ProdProcessMessage implements ProcessMessage{

    @Override
    public void printMessage() {
        System.out.println("Prod Process Message");
    }
}
