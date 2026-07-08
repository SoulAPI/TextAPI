package com.unfamoussoul.textapi.api.strategy.type;

import com.unfamoussoul.textapi.api.strategy.DisplayStrategy;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public final class ActionBarStrategy implements DisplayStrategy {

    private final Consumer<Player> onComplete;

    public ActionBarStrategy(@Nullable Consumer<Player> onComplete) {
        this.onComplete = onComplete;
    }

    @Override
    public void show(@NotNull Component component, @Nullable Player player, @NotNull JavaPlugin plugin) {
        if (player == null || !player.isOnline()) return;
        player.sendActionBar(component);
        if (onComplete != null) {
            onComplete.accept(player);
        }
    }
}

