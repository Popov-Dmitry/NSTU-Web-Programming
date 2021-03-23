package com.github.Popov_Dmitry.nstu.web5;

import java.util.Date;

public class Response {

    public static class ResponseBuilder {

        private StringBuilder stringBuilder = new StringBuilder();

        private boolean[] answerResults = new boolean[3];

        public ResponseBuilder contentType(ContentType type) {
            switch (type) {
                case HTML:
                    System.out.println("Content-Type: text/html");
                    return this;
            }

            return this;
        }

        public ResponseBuilder setCookie() {
            Date date = new Date();
            System.out.println("Set-Cookie: ans1=" + answerResults[0]);
            System.out.println("Set-Cookie: ans2=" + answerResults[1]);
            System.out.println("Set-Cookie: ans3=" + answerResults[2]);
            System.out.println("Set-Cookie: date=" + date.toString() + "\n\n");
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
            System.out.println(stringBuilder.toString());
        }
    }

    public enum ContentType {
        HTML
    }

}
