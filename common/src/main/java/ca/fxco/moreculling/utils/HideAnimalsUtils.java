package ca.fxco.moreculling.utils;

import ca.fxco.moreculling.MoreCulling;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;

import java.util.Map;
import java.util.StringJoiner;
import java.util.TreeMap;

public final class HideAnimalsUtils {

    private HideAnimalsUtils() {}

    /**
     * Client-side only. Animals carrying passengers stay visible so that riding still works.
     */
    public static boolean shouldHide(Entity entity) {
        return entity instanceof Animal
                && entity.level().isClientSide()
                && MoreCulling.CONFIG.hideAnimals
                && !entity.isVehicle();
    }

    /**
     * Updates the option and reports the hidden animals when it gets turned on.
     */
    public static void setHideAnimals(boolean value) {
        boolean wasEnabled = MoreCulling.CONFIG.hideAnimals;
        MoreCulling.CONFIG.hideAnimals = value;
        if (value && !wasEnabled) {
            reportHiddenAnimals();
        }
    }

    private static void reportHiddenAnimals() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            return;
        }

        Map<String, Integer> counts = new TreeMap<>();
        int total = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (shouldHide(entity)) {
                counts.merge(englishName(entity), 1, Integer::sum);
                total++;
            }
        }

        StringJoiner joiner = new StringJoiner(", ");
        counts.forEach((name, count) -> joiner.add(name + " " + count));

        String message = total == 0
                ? "[MoreCulling] No animals to hide nearby"
                : "[MoreCulling] Hidden animals (" + total + "): " + joiner;
        mc.player.displayClientMessage(Component.literal(message), false);
    }

    // Built from the registry id so the name is English whatever the game language is
    private static String englishName(Entity entity) {
        String path = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getPath();
        StringJoiner name = new StringJoiner(" ");
        for (String word : path.split("_")) {
            if (!word.isEmpty()) {
                name.add(Character.toUpperCase(word.charAt(0)) + word.substring(1));
            }
        }
        return name.toString();
    }
}
