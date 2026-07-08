package com.unfamoussoul.textapi.api.strategy.type;

import com.unfamoussoul.sapi.locale.Locale;
import com.unfamoussoul.textapi.api.strategy.DisplayStrategy;
import net.kyori.adventure.text.Component;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.entity.Display;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;
import java.util.logging.Logger;

public final class TextDisplayStrategy implements DisplayStrategy {

    private final Location location;
    private final float viewRange;
    private final long displayDuration;
    private final Consumer<Player> onComplete;
    private final Locale locale;
    private final Logger logger;

    public TextDisplayStrategy(@Nullable Location location, float viewRange,
                               long displayDuration, @Nullable Consumer<Player> onComplete,
                               @Nullable Locale locale, @NotNull Logger logger) {
        this.location = location;
        this.viewRange = viewRange;
        this.displayDuration = displayDuration;
        this.onComplete = onComplete;
        this.locale = locale;
        this.logger = logger;
    }

    @Override
    public void show(@NotNull Component component, @Nullable Player player, @NotNull JavaPlugin plugin) {
        Location spawnLoc = resolveLocation(player);
        if (spawnLoc == null || spawnLoc.getWorld() == null) {
            if (locale != null) {
                String message = locale.messageRaw("error.play.location-required");
                logger.warning(message);
            }
            return;
        }

        plugin.getServer().getRegionScheduler().execute(plugin, spawnLoc, () -> {
            TextDisplay textDisplay = spawnLoc.getWorld().spawn(spawnLoc, TextDisplay.class, entity -> {
                entity.setBillboard(Display.Billboard.CENTER);
                entity.setViewRange(viewRange);
                entity.setSeeThrough(false);
                entity.setShadowed(true);
                entity.setBackgroundColor(Color.fromARGB(100, 0, 0, 0));
                entity.text(component);
                entity.setRotation(spawnLoc.getYaw(), spawnLoc.getPitch());
            });

            if (onComplete != null && player != null) {
                onComplete.accept(player);
            }

            textDisplay.getScheduler().runDelayed(plugin, task -> {
                if (textDisplay.isValid()) {
                    textDisplay.remove();
                }
            }, null, displayDuration);
        });
    }

    private @Nullable Location resolveLocation(@Nullable Player player) {
        if (location != null) return location;
        if (player == null || !player.isOnline()) return null;
        Location eyeLocation = player.getEyeLocation();
        Location position = eyeLocation.add(eyeLocation.getDirection().multiply(2.0));
        return position.setRotation(-eyeLocation.getYaw(), -eyeLocation.getPitch());
    }
}

