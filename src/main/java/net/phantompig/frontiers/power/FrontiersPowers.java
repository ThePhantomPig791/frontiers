package net.phantompig.frontiers.power;

import java.util.HashSet;

public class FrontiersPowers {
    public static final HashSet<String> powers = new HashSet<>();

    public static final String FLIGHT = register("flight");

    public static String register(String name) {
        powers.add(name);
        return name;
    }
}
