package com.github.Popov_Dmitry.nstu.web5;


public class TestCGI {
    public static void main(String[] args) {
        //System.out.println("Set-Cookie: test=good");
        System.out.println("Content-Type: text/html");

        RequestHandler.process();

    }
}
