package com.unfamoussoul.textapi.api.strategy;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface DisplayStrategy {

    void show(@NotNull Component component, @Nullable Player player, @NotNull JavaPlugin plugin);
}

