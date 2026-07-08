package com.unfamoussoul.textapi.api.text;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum AnimationType {
    ACTION_BAR("action_bar"),
    TITLE("title"),
    TEXT_DISPLAY("text_display");

    private final String type;

    @Contract(pure = true)
    AnimationType(@NotNull String type) {
        this.type = type.toLowerCase();
    }

    public static @Nullable AnimationType getByType(@NotNull String strType) {
        String lowerCase = strType.toLowerCase();
        for (AnimationType animationType : AnimationType.values()) {
            if (!animationType.type.equals(lowerCase)) continue;
            return animationType;
        }
        return null;
    }
}

