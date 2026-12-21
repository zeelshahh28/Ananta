package com.ananta;

import com.ananta.math.Vector3;

public class AnantaApplication {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("               ANANTA");
        System.out.println("       THE MATHEMATICS OF EXISTENCE");
        System.out.println("======================================");

        System.out.println("Java Version: " + Runtime.version());
        System.out.println("Mathematical Engine: ACTIVE");
        System.out.println("Brain Engine: PENDING");
        System.out.println("Cosmos Engine: PENDING");
        System.out.println("Quantum Engine: PENDING");

        Vector3 vector = new Vector3(3, 4, 0);

        System.out.println("--------------------------------------");
        System.out.println("Mathematical Engine Test");
        System.out.println("Vector: " + vector);
        System.out.println("Magnitude: " + vector.magnitude());
        System.out.println("--------------------------------------");

        System.out.println("ANANTA initialized successfully.");
    }
}
