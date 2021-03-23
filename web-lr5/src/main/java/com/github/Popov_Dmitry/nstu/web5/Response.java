package com.github.Popov_Dmitry.nstu.web5;

public class Response {

    public static class ResponseBuilder {

        private StringBuilder stringBuilder = new StringBuilder();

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
            return this;
        }

        public void send() {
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
