package com.kth.softlaunchers.enums.idea;

import java.util.ArrayList;
import java.util.List;

public enum IdeaStage {
    CONCEPT("Concept"),
    DEVELOPMENT("Development"),
    PROTOTYPE("Prototype"),
    LAUNCH("Launch"),
    GROWTH("Growth");

    public final String displayName;

    IdeaStage(String displayName) {
        this.displayName = displayName;
    }

    public static List<String> getAllByDisplayName() {
        List<String> displayNames = new ArrayList<>();
        for (IdeaStage stage : IdeaStage.values()) {
            displayNames.add(stage.displayName);
        }
        return displayNames;
    }
}

