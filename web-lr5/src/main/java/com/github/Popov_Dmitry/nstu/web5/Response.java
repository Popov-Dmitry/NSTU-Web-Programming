package com.github.Popov_Dmitry.nstu.web5;

import java.util.Date;

public class Response {

    public static class ResponseBuilder {

        private StringBuilder stringBuilder = new StringBuilder();

        private boolean[] answerResults = new boolean[3];

        public ResponseBuilder ok() {
            //stringBuilder.append("HTTP/1.1 200 OK\n");
            //System.out.println("HTTP/1.1 200 OK");
            return this;
        }

        public ResponseBuilder contentType(ContentType type) {
            switch (type) {
                case HTML:
                    //stringBuilder.append("Content-Type: text/html\n\n");
                    //System.out.println("Content-Type: text/html\n\n");
                    return this;
            }

            return this;
        }

        public ResponseBuilder setCookie() {
            String cookie = stringBuilder.toString();
            //System.out.println("Set-Cookie: test1=" + cookie + "\n\n");
//            stringBuilder.insert(0, "Set-Cookie: test1=" + cookie + "\n\n");
            return this;
        }

        public ResponseBuilder startHtml() {
            stringBuilder.append("<html>");
            return this;
        }

        public ResponseBuilder endHtml() {
            stringBuilder.append("</html>");
            return this;
        }

        public ResponseBuilder answerResult(boolean result,  int id) {
            if(result){
                stringBuilder.append("<p>")
                        .append("Вы ответили верно на ")
                        .append(id + 1)
                        .append(" вопрос")
                        .append("</p>");
            }
            else {
                stringBuilder.append("<p>")
                        .append("Вы ответили не верно на ")
                        .append(id + 1)
                        .append(" вопрос\n")
                        .append("</p>");
            }
            answerResults[id] = result;
            return this;
        }

        public ResponseBuilder lastAnswer(int id, String str) {
            if(id == 1) {
                stringBuilder.append("<p>")
                        .append("Результаты прошлой попытки:\n")
                        .append("</p>");
            }
            if(id == 4) {
                stringBuilder.append("<p>")
                        .append("Дата: ")
                        .append(str)
                        .append("<p>");
                return this;
            }
            stringBuilder.append("<p>")
                    .append("Вопрос №")
                    .append(id)
                    .append(str)
                    .append("<p>");
            return this;
        }

        public void send() {
            //String cookie = stringBuilder.toString();
            //System.out.println("Set-Cookie: test1=" + "cookie" + "\n\n");
            Date date = new Date();
            System.out.println("Set-Cookie: ans1=" + answerResults[0]);
            System.out.println("Set-Cookie: ans2=" + answerResults[1]);
            System.out.println("Set-Cookie: ans3=" + answerResults[2]);
            System.out.println("Set-Cookie: date=" + date.toString() + "\n\n");
            System.out.println(stringBuilder.toString());
        }
    }

    public enum ContentType {
        HTML
    }


//    public static void send() {
//        String output = "<html>" +
//                "<p>Hi there </p>" +
//                "</html>";
//        System.out.println(output);
//    }
}
