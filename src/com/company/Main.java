package com.company;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int size;
        System.out.println("Input count of pile: ");
        size = scanner.nextInt();
        while (size > 5 || size < 0){
            System.out.println("Input count of pile: ");
            size = scanner.nextInt();
        }

        System.out.println("Input count el in pile: ");
        int count = scanner.nextInt();

        ArrayList<Integer> plan = createPlan(size, count);

        System.out.println("Choose the type of game:");
        System.out.println("1. With a person");
        System.out.println("2. With a computer");
        int choose = scanner.nextInt();
        if (choose == 1){
            mainLogicForPeople(plan, 1);
        } else {
            mainLogicForComputer(plan, 1);
        }


    }

    private static ArrayList<Integer> createPlan(int size, int counter) {
        Random random = new Random();
        ArrayList<Integer> plan = new ArrayList<Integer>();
        int i = 0;
        while (i < size){
            int temp = random.nextInt(counter);
            if (temp != 0){
                plan.add(temp);
                i++;
            }
        }

        return plan;
    }

    private static void takeElFromPile(ArrayList<Integer> arr, int number, int count){
        arr.set(number, arr.get(number)-count);
    }

    private static boolean planIsEmpty(ArrayList<Integer> arr){
        int counter = 0;
        for (int i : arr){
            counter += i;
        }

        return counter != 0;
    }

    private static void mainLogicForPeople(ArrayList<Integer> arr, int step){
        Scanner scanner = new Scanner(System.in);


        while (planIsEmpty(arr)) {
            for (int i : arr) {
                System.out.println(i);
            }
            if (step == 1) {
                System.out.println("First player step!");
                System.out.println("Take from pile?");
                int number = scanner.nextInt();
                while (number < 0 || number > arr.size() - 1 || arr.get(number) == 0) {
                    System.out.println("Take from pile?");
                    number = scanner.nextInt();
                }

                System.out.println("Take from count?");
                int count = scanner.nextInt();
                while (count < 1 || count > arr.get(number)) {
                    System.out.println("Take from count?");
                    count = scanner.nextInt();
                }

                takeElFromPile(arr, number, count);
                step = 2;
            } else {
                System.out.println("Second player step!");
                System.out.println("Take from pile?");
                int number = scanner.nextInt();
                while (number < 0 || number > arr.size() - 1 || arr.get(number) == 0) {
                    System.out.println("Take from pile?");
                    number = scanner.nextInt();
                }

                System.out.println("Take from count?");
                int count = scanner.nextInt();
                while (count < 1 || count > arr.get(number)) {
                    System.out.println("Take from count?");
                    count = scanner.nextInt();
                }

                takeElFromPile(arr, number, count);
                step = 1;
            }
        }

        if (step == 2){
            System.out.println("First player win!");
        } else {
            System.out.println("Second player win!");
        }
    }

    private static int[] findBestStep(ArrayList<Integer> arr){
        int totalXor = 0;
        for (int i : arr){
            totalXor ^= i;
        }

        if (totalXor == 0){
            return null;
        }

        for (int i = 0; i < arr.size(); i++){
            int temp = arr.get(i) ^ totalXor;
            if (temp < arr.get(i)){ //если xor < кол-ва элементов в кучке, то ход лучший
                return new int[]{i, arr.get(i) - temp};
            }
        }
        return null;
    }

    private static void mainLogicForComputer(ArrayList<Integer> arr, int step){
        Scanner scanner = new Scanner(System.in);

        while (planIsEmpty(arr)) {
            for (int i : arr) {
                System.out.println(i);
            }

            if (step == 1){
                System.out.println("First player step!");
                System.out.println("Take from pile?");
                int number = scanner.nextInt();
                while (number < 0 || number > arr.size() - 1 || arr.get(number) == 0) {
                    System.out.println("Take from pile?");
                    number = scanner.nextInt();
                }

                System.out.println("Take from count?");
                int count = scanner.nextInt();
                while (count < 1 || count > arr.get(number)) {
                    System.out.println("Take from count?");
                    count = scanner.nextInt();
                }

                takeElFromPile(arr, number, count);
                step = 2;
            } else {
                System.out.println("Computer step!");
                int[] temp = findBestStep(arr);
                if (temp != null){
                    takeElFromPile(arr, temp[0], temp[1]);
                } else {
                    for (int k : arr){
                        if (k != 0){
                            takeElFromPile(arr, k, 1);
                        }
                    }
                }
                step = 1;
            }
        }

        if (step == 2){
            System.out.println("First player win!");
        } else {
            System.out.println("Computer win!");
        }
    }

}
