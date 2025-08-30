package fr.aarize.tombmaster;

import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class BlockBreakListener implements Listener {

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();

        if (block.getType() == Material.SKULL && TombManager.tombs.containsKey(block.getLocation())) {
            Player player = event.getPlayer();
            Location loc = block.getLocation();

            // Pas de drop de la tête
            event.setCancelled(false);

            // Supprimer block
            block.setType(Material.AIR);

            // Rendre stuff
            ItemStack[] items = TombManager.tombs.get(loc);
            for (ItemStack item : items) {
                if (item != null) {
                    block.getWorld().dropItemNaturally(loc, item);
                }
            }

            // Supprimer la tombe
            TombManager.tombs.remove(loc);

            // Supprimer l’hologramme DecentHolograms
            if (TombManager.holograms.containsKey(loc)) {
                Hologram holo = TombManager.holograms.get(loc);
                holo.delete();
                TombManager.holograms.remove(loc);
            }

            player.sendMessage(ChatColor.GREEN + "Tu as récupéré les affaires de la tombe !");
        }
    }
}
