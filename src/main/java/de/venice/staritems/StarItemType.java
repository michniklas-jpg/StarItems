package de.venice.staritems;

import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;

public enum StarItemType {

    PICKAXE("pickaxe", Material.NETHERITE_PICKAXE, "Stern-Spitzhacke", NamedTextColor.AQUA),
    SHOVEL("shovel", Material.NETHERITE_SHOVEL, "Stern-Schaufel", NamedTextColor.GREEN),
    AXE("axe", Material.NETHERITE_AXE, "Stern-Axt", NamedTextColor.GOLD);

    private final String key;
    private final Material material;
    private final String displayName;
    private final NamedTextColor color;

    StarItemType(String key, Material material, String displayName, NamedTextColor color) {
        this.key = key;
        this.material = material;
        this.displayName = displayName;
        this.color = color;
    }

    public String getKey() {
        return key;
    }

    public String getConfigPath() {
        return key;
    }

    public Material getMaterial() {
        return material;
    }

    public String getDisplayName() {
        return displayName;
    }

    public NamedTextColor getColor() {
        return color;
    }

    public static StarItemType byKey(String key) {
        if (key == null) return null;
        for (StarItemType type : values()) {
            if (type.key.equalsIgnoreCase(key)) return type;
        }
        return null;
    }
}
