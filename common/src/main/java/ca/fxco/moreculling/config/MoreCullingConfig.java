package ca.fxco.moreculling.config;

import ca.fxco.moreculling.MoreCulling;
import ca.fxco.moreculling.api.config.ConfigAdditions;
import ca.fxco.moreculling.api.config.ConfigOptionImpact;
import ca.fxco.moreculling.api.config.defaults.ConfigBooleanOption;
import ca.fxco.moreculling.config.option.LeavesCullingMode;
import ca.fxco.moreculling.utils.HideAnimalsUtils;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

import java.util.ArrayList;
import java.util.List;

@Config(name = "moreculling")
public class MoreCullingConfig implements ConfigData {

    @ConfigEntry.Gui.Excluded
    public int version = 0;

    // You can disable the sodium menu in the config
    public boolean enableSodiumMenu = true;

    public List<String> dontCull = new ArrayList<>();

    public boolean cloudCulling = true;

    public boolean signTextCulling = true;

    public boolean rainCulling = true;

    public boolean useBlockStateCulling = true;

    public boolean useCustomItemFrameRenderer = true;

    public boolean itemFrameMapCulling = true;

    public boolean useItemFrameLOD = true;

    public int itemFrameLODRange = 128; // default 128 blocks away

    public boolean useItemFrame3FaceCulling = true;

    public float itemFrame3FaceCullingRange = 4F; // default 4 blocks away

    public boolean paintingCulling = true;

    public LeavesCullingMode leavesCullingMode = LeavesCullingMode.DEFAULT;

    public int leavesCullingAmount = 2;

    public boolean includeMangroveRoots = false;

    public boolean endGatewayCulling = false;

    public boolean beaconBeamCulling = true;

    public boolean useOnModdedBlocksByDefault = true;

    // Client-side only: don't render, tick or target animals
    public boolean hideAnimals = false;

    public Object2BooleanOpenHashMap<String> modCompatibility = new Object2BooleanOpenHashMap<>() {{
        put("minecraft", true);
    }};

    static {
        ConfigAdditions.addOption("general", new ConfigBooleanOption(
                "moreculling.config.option.hideAnimals",
                HideAnimalsUtils::setHideAnimals,
                () -> MoreCulling.CONFIG.hideAnimals,
                null,
                false,
                ConfigOptionImpact.HIGH,
                null
        ));
    }
}
