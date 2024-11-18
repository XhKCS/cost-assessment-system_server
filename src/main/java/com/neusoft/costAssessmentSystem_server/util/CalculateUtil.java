package com.neusoft.costAssessmentSystem_server.util;

public class CalculateUtil {

    public static int calculateFp(String functionType, String complexity) {
        int result = -1;
        if (functionType==null || complexity==null
                || functionType.isEmpty() || complexity.isEmpty()) {
            System.out.println("functionType: "+functionType);
            System.out.println("complexity: "+complexity);
            return -1;
        }
        switch (functionType) {
            case "ILF" :
                if (complexity.equals("低")) {
                    result = 7;
                }
                else if (complexity.equals("中")){
                    result = 10;
                }
                else {
                    result = 15;
                }
                break;
            case "EIF" :
                if (complexity.equals("低")) {
                    result = 5;
                }
                else if (complexity.equals("中")){
                    result = 7;
                }
                else {
                    result = 10;
                }
                break;
            case "EI" :
                if (complexity.equals("低")) {
                    result = 3;
                }
                else if (complexity.equals("中")){
                    result = 4;
                }
                else {
                    result = 6;
                }
                break;
            case "EO" :
                if (complexity.equals("低")) {
                    result = 4;
                }
                else if (complexity.equals("中")){
                    result = 5;
                }
                else {
                    result = 7;
                }
                break;
            case "EQ" :
                if (complexity.equals("低")) {
                    result = 3;
                }
                else if (complexity.equals("中")){
                    result = 4;
                }
                else {
                    result = 6;
                }
                break;
            default:
                System.out.println("functionType参数错误");
        }
        return result;
    }

    public static double calculateVaf(String gscValues) {
        int sum_di = 0;
        for (int i=0; i < 14; i++) {
            sum_di += (int)(gscValues.charAt(i) - '0');
        }
        double vaf = sum_di * 0.01 + 0.65;
//        System.out.println("vaf = "+vaf);
        return vaf;
    }
}
