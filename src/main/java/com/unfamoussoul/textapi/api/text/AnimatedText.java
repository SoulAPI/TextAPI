package com.unfamoussoul.textapi.api.text;

import com.unfamoussoul.textapi.api.strategy.DisplayStrategy;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class AnimatedText {

    private final String text;
    private final boolean useMinimessage;
    private final DisplayStrategy strategy;

    public AnimatedText(@NotNull Builder builder) {
        this.text = builder.getText();
        this.useMinimessage = builder.isUseMinimessage();
        this.strategy = builder.buildStrategy();
    }

    /**
     * Запускает отображение текста для указанного игрока.
     *
     * @param player игрок, которому будет показан текст
     * @param plugin плагин для регистрации задач
     */
    public void play(@NotNull Player player, @NotNull JavaPlugin plugin) {
        strategy.show(parseText(), player, plugin);
    }

    /**
     * Запускает отображение TextDisplay на заданной локации без привязки к игроку.
     * Работает только для {@link AnimationType#TEXT_DISPLAY}.
     * Локация должна быть задана через {@link Builder#location(Location)}.
     *
     * @param plugin плагин для регистрации задач
     * @throws IllegalStateException если target не TEXT_DISPLAY или локация не задана
     */
    public void play(@NotNull JavaPlugin plugin) {
        strategy.show(parseText(), null, plugin);
    }

    private Component parseText() {
        if (useMinimessage) {
            return MiniMessage.miniMessage().deserialize(text);
        }
        return Component.text(text);
    }
}
