package me.cucumber;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;

import java.util.List;

import static me.cucumber.Commands.CodeCommand.code;
import static me.cucumber.Main.*;

public class Listener implements org.bukkit.event.Listener {
    @EventHandler
    public static void onClick(InventoryClickEvent e){
        Player p = (Player)e.getWhoClicked();
        if(p.hasMetadata("codeOpened")){
            e.setCancelled(true);
            if(e.getSlot() == 22){
                if(db.hasPlayer(p.getName()) && !p.hasPermission(bypass)){
                    p.sendMessage(ChatColor.translateAlternateColorCodes('&', codeError));
                    p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO,1,1);
                }
                else if (p.getStatistic(Statistic.PLAY_ONE_MINUTE) < requiredTime){
                    p.sendMessage(ChatColor.translateAlternateColorCodes('&', lackOfTime));
                    p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO,1,1);
                }
                else{
                    if(!db.hasPlayer(p.getName())) db.setCode(p.getName(), code);

                    codeUsed = codeUsed.replace("%code%", code);
                    p.sendMessage(ChatColor.translateAlternateColorCodes('&', codeUsed));
                    p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_YES,1,1);

                    List<String> commands = codeCommands.get(code);
                    List<String> lore = codeLores.get(code);

                    for(String line : commands){
                        line = line.replace("$player", p.getName());
                        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), line);
                    }
                    for(String line : lore){
                        p.sendMessage(ChatColor.translateAlternateColorCodes('&', line));
                    }
                }
                p.closeInventory();
            }
        }
    }

    @EventHandler
    public static void onClose(InventoryCloseEvent e){
        Player p = (Player) e.getPlayer();
        if(p.hasMetadata("codeOpened")){
            p.removeMetadata("codeOpened", Main.getInstance());
        }
    }
}