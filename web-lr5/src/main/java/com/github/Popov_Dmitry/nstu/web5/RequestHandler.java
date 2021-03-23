package com.github.Popov_Dmitry.nstu.web5;

import java.util.ArrayList;
import java.util.List;

public class RequestHandler {
    public static void process() {
        String requestMethod = System.getenv("REQUEST_METHOD");

        Response.ResponseBuilder responseBuilder = new Response.ResponseBuilder()
                .ok()
                .contentType(Response.ContentType.HTML)
                .startHtml();


        if(requestMethod.equalsIgnoreCase("GET")) {
            String queryString = System.getenv("QUERY_STRING");
            String[] tmpParams = queryString.split("&");
            List<String> params = new ArrayList<>();
            for(int i = 0; i < tmpParams.length; i++) {
                params.add(tmpParams[i].split("[a][n][s][0-9]+[=]")[1]);
            }
            for (int i = 0; i < params.size(); i++) {
                responseBuilder.answerResult(Checker.check(params.get(i), i), i);
            }
            responseBuilder.endHtml().send();
        }
        if(requestMethod.equalsIgnoreCase("POST")) {

        }
    }

}
