package com.unfamoussoul.textapi.api;

import com.unfamoussoul.sapi.SAPI;
import com.unfamoussoul.sapi.locale.Locale;
import com.unfamoussoul.sapi.module.ModuleAPI;
import com.unfamoussoul.textapi.api.text.AnimatedText;
import com.unfamoussoul.textapi.api.text.AnimationType;
import com.unfamoussoul.textapi.api.text.Builder;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.function.Consumer;
import java.util.logging.Logger;

public class TextModuleAPI extends ModuleAPI {

    private final Locale locale;
    private final Logger logger;
    private final SAPI plugin;

    public TextModuleAPI(Locale locale, Logger logger, SAPI plugin) {
        this.locale = locale;
        this.logger = logger;
        this.plugin = plugin;
    }

    @SuppressWarnings("unchecked")
    @Override
    public Object call(@NotNull String method, Map<String, Object> args) {
        String builderConst = "builder";

        return switch (method) {
            case "createBuilder" -> {
                String text = (String) args.get("text");

                yield createBuilder(text).locale(locale).logger(logger);
            }
            case "type" -> {
                Builder builder = (Builder) args.get(builderConst);
                Object typeObject = args.get("type");
                AnimationType type = (typeObject instanceof AnimationType) ?
                        (AnimationType) typeObject :
                        AnimationType.getByType(typeObject.toString());

                yield builder.type(type);
            }
            case "onComplete" -> {
                Builder builder = (Builder) args.get(builderConst);
                Consumer<Player> onComplete = (Consumer<Player>) args.get("onComplete");

                yield builder.onComplete(onComplete);
            }
            case "useMinimessage" -> {
                Builder builder = (Builder) args.get(builderConst);
                boolean use = (boolean) args.get("use");

                yield builder.useMinimessage(use);
            }
            case "viewRange" -> {
                Builder builder = (Builder) args.get(builderConst);
                float range = (float) args.get("range");

                yield builder.viewRange(range);
            }
            case "location" -> {
                Builder builder = (Builder) args.get(builderConst);
                Location location = (Location) args.get("location");

                yield builder.location(location);
            }
            case "displayDuration" -> {
                Builder builder = (Builder) args.get(builderConst);
                long ticks = (long) args.get("ticks");

                yield builder.displayDuration(ticks);
            }
            case "build" -> {
                Builder builder = (Builder) args.get(builderConst);

                yield builder.build();
            }
            case "playPlayer" -> {
                Builder builder = (Builder) args.get(builderConst);
                AnimatedText animatedText = (AnimatedText) args.get("animatedText");

                Player player = (Player) args.get("player");

                if (builder != null) {
                    builder.play(player, plugin);
                    yield true;
                } else if (animatedText != null) {
                    animatedText.play(player, plugin);
                    yield true;
                }
                yield false;
            }
            case "play" -> {
                Builder builder = (Builder) args.get(builderConst);
                AnimatedText animatedText = (AnimatedText) args.get("animatedText");

                if (builder != null) {
                    builder.play(plugin);
                    yield true;
                } else if (animatedText != null) {
                    animatedText.play(plugin);
                    yield true;
                }
                yield false;
            }
            default -> null;
        };
    }

    @Contract(value = "_ -> new", pure = true)
    private @NotNull Builder createBuilder(String text) {
        return new Builder(text);
    }
}
