package org.InfoExample.testForRC.Listener;
import org.InfoExample.testForRC.TestForRC;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerItemDamageEvent;

public class ArmorDuraListener implements Listener {

    private final TestForRC plugin;

    public ArmorDuraListener(TestForRC plugin) {
        this.plugin = plugin;
    }


    @EventHandler
    public void onHit(EntityDamageByEntityEvent event){
        event.getEntity().sendMessage(String.valueOf(event.getDamager()));



    }


    @EventHandler
    public void itemCheck(PlayerItemDamageEvent event){
        event.getPlayer().sendMessage(String.valueOf(event.getItem()));
        double armorModifier = plugin.getConfig().getDouble("durability-modifier.armor");
        String eventDamage = String.valueOf(event.getDamage());
        if(event.getItem().getType().name().endsWith("_HELMET") ||event.getItem().getType().name().endsWith("_CHESTPLATE")|| event.getItem().getType().name().endsWith("_LEGGINGS")||event.getItem().getType().name().endsWith("_BOOTS") ){
            Bukkit.broadcastMessage("Armor modifier: " + armorModifier);
            int finalDamage = event.getDamage() / (int) this.plugin.getConfig().getDouble("durability-modifier.armor");
            event.setDamage(finalDamage);
        }
    }
}

