package fr.aarize.tombmaster;

import eu.decentsoftware.holograms.api.DHAPI;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Skull;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerDeathListener implements Listener {

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        Location loc = player.getLocation();

        // 1) Placer une tête
        Block skullBlock = loc.getBlock();
        skullBlock.setType(Material.SKULL);

        Skull skull = (Skull) skullBlock.getState();
        skull.setSkullType(org.bukkit.SkullType.PLAYER);
        skull.setOwner(player.getName());
        skull.update();

        // 2) Sauvegarder stuff
        TombManager.tombs.put(skullBlock.getLocation(), player.getInventory().getContents());

        // 3) Supprimer drops naturels
        event.getDrops().clear();

        // 4) Créer hologramme avec DecentHolograms
            String holoName = "tomb_" + player.getName() + "_" + System.currentTimeMillis();
            Hologram holo = DHAPI.createHologram(
                    holoName,
                    loc.clone().add(0.5, 1.5, 0.5),
                    java.util.Arrays.asList(ChatColor.RED + "Tombe de " + player.getName())
        );


        TombManager.holograms.put(skullBlock.getLocation(), holo);
    }
}

