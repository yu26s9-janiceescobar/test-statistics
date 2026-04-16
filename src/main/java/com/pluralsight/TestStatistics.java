package com.pluralsight;
import  java.util.Arrays;

public class TestStatistics {
    public static void main(String[] args){
        int[] testScore = getTestScores();

        System.out.printf("Average: %.2f%% %n", getAverage(testScore));
        System.out.printf("Highest Score: %d%% %n", getHighestScore(testScore));
        System.out.printf("Lowest Score: %d%% %n", getLowestScores(testScore));
        System.out.printf("Median: %.2f%% %n", getMedian(testScore));
    }

    public static int[] getTestScores(){
        int[] testScores = {65, 70, 50, 95, 84, 99, 68, 78, 92, 88};
        Arrays.sort(testScores);
        return testScores;

    }
    public static double getAverage(int[] testScores){
        double sum = 0;
        double avg;
        for (int i = 0; i < testScores.length; i++) {
            sum += testScores[i];
        }
        avg = sum / testScores.length;
        return avg;
    }
    public static int getHighestScore(int[] testScores){
        return testScores[testScores.length-1];
    }
    public static int getLowestScores(int[] testScores){
        return testScores[0];
    }
    public static double getMedian(int[] testScores){
        int length = testScores.length;;
        if (length % 2 == 0){
            return (double)(testScores[length/2 - 1] + testScores[length/2]) / 2;
        }
        else{
            return testScores[length/2];
        }
    }
}
