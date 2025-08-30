package fr.aarize.tombmaster;

import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class TombManager {
    public static Map<Location, ItemStack[]> tombs = new HashMap<>();
    public static Map<Location, Hologram> holograms = new HashMap<>();
}
