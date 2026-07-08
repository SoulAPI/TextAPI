package com.unfamoussoul.textapi.api.text;

import com.unfamoussoul.sapi.locale.Locale;
import com.unfamoussoul.textapi.api.strategy.DisplayStrategy;
import com.unfamoussoul.textapi.api.strategy.type.ActionBarStrategy;
import com.unfamoussoul.textapi.api.strategy.type.TextDisplayStrategy;
import com.unfamoussoul.textapi.api.strategy.type.TitleStrategy;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Билдер для создания {@link AnimatedText}.
 */
public class Builder {

        private final String text;
        private AnimationType type = AnimationType.ACTION_BAR;
        private Consumer<Player> onComplete;
        private boolean useMinimessage = true;
        private float viewRange = 10f;
        private Location location;
        private long displayDuration = 60L;
        private Locale locale;
        private Logger logger;

        public Builder(@NotNull String text) {
            this.text = text;
        }

        /**
         * Установить тип отображения.
         */
        public Builder type(AnimationType type) {
            if (type == null) {
                if (logger != null) logger.log(Level.SEVERE, "type is null (text: {})", text);
                return this;
            }

            this.type = type;
            return this;
        }

        /**
         * Код, который будет задействован при завершении отображения.
         */
        public Builder onComplete(@NotNull Consumer<Player> onComplete) {
            this.onComplete = onComplete;
            return this;
        }

        /**
         * Использовать ли MiniMessage для парсинга текста (по умолчанию true).
         */
        public Builder useMinimessage(boolean use) {
            this.useMinimessage = use;
            return this;
        }

        /**
         * Дальность видимости TextDisplay (по умолчанию 10).
         */
        public Builder viewRange(float range) {
            this.viewRange = range;
            return this;
        }

        /**
         * Локация для спавна TextDisplay.
         * Если не задана — спавнится перед глазами игрока.
         */
        public Builder location(@Nullable Location location) {
            this.location = location;
            return this;
        }

        /**
         * Длительность отображения в тиках (по умолчанию 60 = 3 секунды).
         */
        public Builder displayDuration(long ticks) {
            this.displayDuration = Math.max(1, ticks);
            return this;
        }

        public Builder locale(@Nullable Locale locale) {
            this.locale = locale;
            return this;
        }

        public Builder logger(@Nullable Logger logger) {
            this.logger = logger;
            return this;
        }

        /**
         * Построить {@link AnimatedText}.
         */
        public AnimatedText build() {
            return new AnimatedText(this);
        }

        /**
         * Построить и сразу запустить отображение для игрока.
         */
        public void play(@NotNull Player player, @NotNull JavaPlugin plugin) {
            build().play(player, plugin);
        }

        /**
         * Построить и сразу запустить TextDisplay на заданной локации (без игрока).
         */
        public void play(@NotNull JavaPlugin plugin) {
            build().play(plugin);
        }

        DisplayStrategy buildStrategy() {
            return switch (type) {
                case ACTION_BAR -> new ActionBarStrategy(onComplete);
                case TITLE -> new TitleStrategy(displayDuration, onComplete);
                case TEXT_DISPLAY -> new TextDisplayStrategy(location, viewRange, displayDuration, onComplete, locale, logger);
            };
        }

    public String getText() {
        return text;
    }

    public boolean isUseMinimessage() {
        return useMinimessage;
    }
}