package com.github.Popov_Dmitry.nstu.web5;

public class Checker {

    private static final String FIRST_ANSWER = "httpd.conf";
    private static final String SECOND_ANSWER = "extra";
    private static final String THIRD_ANSWER = "AllNone";

    public static boolean check(String answer, int id) {
        switch (id) {
            case 0:
                return answer.equalsIgnoreCase(FIRST_ANSWER);
            case 1:
                return answer.equalsIgnoreCase(SECOND_ANSWER);
            case 2:
                return answer.equalsIgnoreCase(THIRD_ANSWER);
        }
        return false;
    }
}
