package com.github.Popov_Dmitry.nstu.web5;


public class TestCGI {
    public static void main(String[] args) {
        //System.out.println("Content-Type: text/html\n\n");
        System.out.println("Content-Type: text/html\n\n");
        RequestHandler.process();

    }
}
