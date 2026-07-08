package com.unfamoussoul.textapi.api.strategy.type;

import com.unfamoussoul.textapi.api.strategy.DisplayStrategy;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Duration;
import java.util.function.Consumer;

public final class TitleStrategy implements DisplayStrategy {

    private final long displayDuration;
    private final Consumer<Player> onComplete;

    public TitleStrategy(long displayDuration, @Nullable Consumer<Player> onComplete) {
        this.displayDuration = displayDuration;
        this.onComplete = onComplete;
    }

    @Override
    public void show(@NotNull Component component, @Nullable Player player, @NotNull JavaPlugin plugin) {
        if (player == null || !player.isOnline()) return;
        player.showTitle(Title.title(
                component,
                Component.empty(),
                Title.Times.times(
                        Duration.ZERO,
                        Duration.ofMillis(displayDuration * 50L),
                        Duration.ofMillis(200)
                )
        ));
        if (onComplete != null) {
            onComplete.accept(player);
        }
    }
}

