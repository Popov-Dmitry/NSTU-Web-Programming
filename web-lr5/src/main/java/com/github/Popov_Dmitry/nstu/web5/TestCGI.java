package com.github.Popov_Dmitry.nstu.web5;

public class TestCGI {
    public static void main(String[] args) {
        String type = "Content-Type: text/html\n\n";
        String output = "<html>" +
                "<p>Hi there </p>" +
                "</html>";
        System.out.println(type);
        System.out.println(output);

        String a = System.getenv("REQUEST_METHOD");
        System.out.println(a);
    }
}
