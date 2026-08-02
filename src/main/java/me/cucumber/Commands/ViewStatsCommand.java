package me.cucumber.Commands;

import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

import static me.cucumber.Main.admin;
import static me.cucumber.Main.db;

public class ViewStatsCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, @NonNull String[] args) {
        if(!(sender instanceof Player)){
            return false;
        }
        Player p = (Player) sender;
        if(!p.hasPermission(admin)){
            p.sendMessage(ChatColor.RED+"[X] Ошибка! У вас нет прав!");
            p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO,1,1);
            return true;
        }
        if(args.length != 1){
            p.sendMessage(ChatColor.RED+"[X] Ошибка! Синтаксис команды: /viewcodestats <игрок> / top");
            p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO,1,1);
            return true;
        }
        if (args[0].equalsIgnoreCase("top")) {
            List<Map.Entry<String, Integer>> top = db.getTop();

            if (top == null || top.isEmpty()) {
                p.sendMessage(ChatColor.RED + "[X] Ошибка! Датабаза пуста!");
                p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1, 1);
                return true;
            }

            p.sendMessage(ChatColor.GOLD + "-| Топ популярных кодов |-");
            int place = 1;
            for (Map.Entry<String, Integer> entry : top) {
                p.sendMessage(ChatColor.YELLOW + "#" + place + " - " + entry.getKey() + " - " + entry.getValue() + " использований");
                place++;
            }
            p.sendMessage(ChatColor.GOLD + "-----------------------");
        }
        else{
            String code = db.getPlayer(args[0]);
            if(code == null){
                p.sendMessage(ChatColor.RED+"[X] Ошибка! Данный игрок не использовал промокод!");
                p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO,1,1);
                return true;
            }
            p.sendMessage(ChatColor.GREEN+"Игрок найден в базе данных! Он использовал промокод "+code);
            p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_YES,1,1);

        }
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, @NonNull String[] args) {
        return List.of("<игрок>", "top");
    }
}
