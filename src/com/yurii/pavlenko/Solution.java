package com.yurii.pavlenko;

/**
 * Navigation module simulating planetary tracking using enum methods.
 */
public class Solution {
    public static void main(String[] args) {
        // Initialize current direction
        CelestialBody currentTarget = CelestialBody.MARS;

        // Display the official name using name()
        String planetName = currentTarget.name();
        System.out.println("Current target: " + planetName);

        // Display the ordinal number (index)
        int planetIndex = currentTarget.ordinal();
        System.out.println("Target index: " + planetIndex);

        // Convert string from "Command Center" to Enum using valueOf()
        String commandFromCenter = "JUPITER";
        CelestialBody newTarget = CelestialBody.valueOf(commandFromCenter);

        System.out.println("New navigation target set to: " + newTarget);
    }
}