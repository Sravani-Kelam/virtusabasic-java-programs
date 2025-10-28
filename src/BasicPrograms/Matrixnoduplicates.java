package BasicPrograms;

import java.util.Scanner;

public class Matrixnoduplicates {
    public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int rows = 2, cols = 3;
                int[] sensors = new int[rows * cols];

                System.out.println("Enter " + (rows * cols) + " sensor IDs:");
                for (int i = 0; i < sensors.length; i++) {
                    sensors[i] = sc.nextInt();
                }
                for (int i = 0; i < sensors.length; i++) {
                    for (int j = i + 1; j < sensors.length; j++) {
                        if (sensors[i] == sensors[j]) {
                            System.out.println("Error: Duplicate ID detected (" + sensors[i] + "). Matrix construction aborted.");
                            return;
                        }
                    }
                }
                System.out.println("\nSensor Grid:");
                int k = 0;
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        System.out.print(sensors[k++] + " ");
                    }
                    System.out.println();
                }
            }
        }

