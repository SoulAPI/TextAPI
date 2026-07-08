package com.unfamoussoul.textapi;

import com.unfamoussoul.sapi.SAPI;
import com.unfamoussoul.sapi.api.module.ModulePriority;
import com.unfamoussoul.sapi.module.SAPIModule;
import com.unfamoussoul.textapi.api.TextModuleAPI;

@ModulePriority(1)
@SuppressWarnings("unused")
public class TextAPI extends SAPIModule {

    public TextAPI(SAPI plugin) {
        super(plugin);
    }

    @Override
    public void onEnable() {
        loadLocale(getDefaultLanguage(), "en_US", "ru_RU");
        setAPI(new TextModuleAPI(getLocale(), getLogger(), getPlugin()));
    }
}

