package com.github.Popov_Dmitry.nstu.web5;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RequestHandler {
    public static void process() {
        String requestMethod = System.getenv("REQUEST_METHOD");
        String cookie = System.getenv("HTTP_COOKIE");


        Response.ResponseBuilder responseBuilder = new Response.ResponseBuilder()
                .contentType(Response.ContentType.HTML)
                .startHtml();


        if(requestMethod.equalsIgnoreCase("GET")) {
            String queryString = System.getenv("QUERY_STRING");
            String[] tmpParams = queryString.split("&");
            List<String> params = new ArrayList<>();
            for(int i = 0; i < tmpParams.length; i++) {
                if(i == 2) {
                    StringBuilder param3 = new StringBuilder();
                    for(int j = 0; j < tmpParams.length - 2; j ++) {
                        param3.append(tmpParams[i + j].split("[a][n][s][0-9]+[=]")[1]);
                    }
                    params.add(param3.toString());
                    //params.add(tmpParams[i].split("[a][n][s][0-9]+[=]")[1] + tmpParams[i + 1].split("[a][n][s][0-9]+[=]")[1]);
                    break;
                }
                params.add(tmpParams[i].split("[a][n][s][0-9]+[=]")[1]);
            }
            for (int i = 0; i < params.size(); i++) {
                responseBuilder.answerResult(Checker.check(params.get(i), i), i);
            }

            if(cookie.contains("ans1=true;")) {
                responseBuilder.lastAnswer(1, " - верно\n");
            }
            else {
                responseBuilder.lastAnswer(1, " - не верно\n");
            }
            if(cookie.contains("ans2=true;")) {
                responseBuilder.lastAnswer(2, " - верно\n");
            }
            else {
                responseBuilder.lastAnswer(2, " - не верно\n");
            }
            if(cookie.contains("ans3=true;")) {
                responseBuilder.lastAnswer(3, " - верно\n");
            }
            else {
                responseBuilder.lastAnswer(3, " - не верно\n");
            }

            String[] cookies = cookie.split(";");
            for(int i = 0; i < cookies.length; i++) {
                if(cookies[i].contains("date=")){
                    responseBuilder.lastAnswer(4, cookies[i].split("=")[1]);
                    break;
                }
            }
            responseBuilder.endHtml().setCookie().send();

        }
        if(requestMethod.equalsIgnoreCase("POST")) {
            StringBuilder stringBuilder = new StringBuilder();
            Scanner sc = new Scanner(System.in);
            while (sc.hasNext()) {
                stringBuilder.append(sc.next());
            }
            String[] tmpParams = stringBuilder.toString().split("&");
            List<String> params = new ArrayList<>();
            for(int i = 0; i < tmpParams.length; i++) {
                if(i == 2) {
                    StringBuilder param3 = new StringBuilder();
                    for(int j = 0; j < tmpParams.length - 2; j ++) {
                        param3.append(tmpParams[i + j].split("[a][n][s][0-9]+[=]")[1]);
                    }
                    params.add(param3.toString());
                    //params.add(tmpParams[i].split("[a][n][s][0-9]+[=]")[1] + tmpParams[i + 1].split("[a][n][s][0-9]+[=]")[1]);
                    break;
                }
                params.add(tmpParams[i].split("[a][n][s][0-9]+[=]")[1]);
            }
            for (int i = 0; i < params.size(); i++) {
                responseBuilder.answerResult(Checker.check(params.get(i), i), i);
            }

            if(cookie.contains("ans1=true;")) {
                responseBuilder.lastAnswer(1, " - верно\n");
            }
            else {
                responseBuilder.lastAnswer(1, " - не верно\n");
            }
            if(cookie.contains("ans2=true;")) {
                responseBuilder.lastAnswer(2, " - верно\n");
            }
            else {
                responseBuilder.lastAnswer(2, " - не верно\n");
            }
            if(cookie.contains("ans3=true;")) {
                responseBuilder.lastAnswer(3, " - верно\n");
            }
            else {
                responseBuilder.lastAnswer(3, " - не верно\n");
            }

            String[] cookies = cookie.split(";");
            for(int i = 0; i < cookies.length; i++) {
                if(cookies[i].contains("date=")){
                    responseBuilder.lastAnswer(4, cookies[i].split("=")[1]);
                    break;
                }
            }
            responseBuilder.endHtml().setCookie().send();
        }
    }

}
