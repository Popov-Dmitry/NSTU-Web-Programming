package com.github.Popov_Dmitry.nstu.web5;

import java.util.ArrayList;
import java.util.List;

public class TestCGI {
    public static void main(String[] args) {
        String answerCode = "HTTP/1.1 200 OK";
        String type = "Content-Type: text/html\n\n";
        String output = "<html>" +
                "<p>Hi there </p>" +
                "</html>";
        System.out.println(type);
        System.out.println(output);

        String requestMethod = System.getenv("REQUEST_METHOD");

        if(requestMethod.equalsIgnoreCase("GET")) {
            String queryString = System.getenv("QUERY_STRING");
            String[] tmpParams = queryString.split("&");
            List<String> params = new ArrayList<>();
            for(int i = 0; i < tmpParams.length; i++) {
                params.add(tmpParams[i].split("[a][n][s][0-9]+[=]")[1]);
            }
            System.out.println(params.toString());
        }
        if(requestMethod.equalsIgnoreCase("POST")) {

        }

    }
}
