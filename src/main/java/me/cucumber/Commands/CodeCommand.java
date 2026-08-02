package me.cucumber.Commands;

import me.cucumber.Main;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.metadata.FixedMetadataValue;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static me.cucumber.Main.*;

public class CodeCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, @NonNull String[] args) {
        if(!(sender instanceof Player)){
            return false;
        }
        Player p = (Player) sender;
        if(args.length != 1){
            p.sendMessage(ChatColor.RED+"[X] Синтаксис команды: /code <промокод>");
            p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO,1,1);
            return true;
        }
        if(args[0].equalsIgnoreCase("reload")){
            if(!p.hasPermission(admin)){
                p.sendMessage(ChatColor.RED+"[X] Ошибка! Нет прав!");
                p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO,1,1);
            }
            else{
                p.playSound(p.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT,1,1);
                p.sendMessage(ChatColor.GREEN+"Успешно перезагружено!");
                Main.getInstance().reloadConfig();
            }
            return true;
        }
        if(!codeCommands.containsKey(args[0])){
                p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO,1,1);
                p.sendMessage(ChatColor.RED+"[X] Данного кода не существует!");
                return true;
        }
        codeInv = Bukkit.createInventory(null, 45, ChatColor.GRAY+"Промокоды");
        code = args[0];

        ItemStack glass1 = new ItemStack(Material.RED_STAINED_GLASS_PANE);
        ItemMeta glass1M = glass1.getItemMeta();
        glass1M.setDisplayName(ChatColor.YELLOW+" ");
        glass1.setItemMeta(glass1M);

        ItemStack glass2 = new ItemStack(Material.ORANGE_STAINED_GLASS_PANE);
        glass2.setItemMeta(glass1M);

        ItemStack obj = new ItemStack(Material.MINECART);
        ItemMeta objM = obj.getItemMeta();
        objM.setDisplayName(ChatColor.YELLOW+" ");
        if(db.hasPlayer(p.getName()) && !p.hasPermission(bypass)){
            objM.setLore(Arrays.asList("",ChatColor.RED+"Упс! Вы забирали промокод!"));
            obj.setItemMeta(objM);
        }
        else if(p.getStatistic(Statistic.PLAY_ONE_MINUTE) < requiredTime){
            objM.setLore(Arrays.asList("",ChatColor.RED+"Вы наиграли меньше "+requiredTime+" минут!"));
            obj.setItemMeta(objM);
        }
        else{
            obj.setType(Material.TNT_MINECART);
            List<String> rawLore = codeLores.get(code);
            List<String> coloredLore = new ArrayList<>();
            for (String line : rawLore) {
                coloredLore.add(ChatColor.translateAlternateColorCodes('&', line));
            }
            objM.setLore(coloredLore);
            obj.setItemMeta(objM);
        }

        for(int i=0;i<10;i++){
            codeInv.setItem(i, glass1);
        }
        codeInv.setItem(10, glass2);
        codeInv.setItem(16, glass2);
        codeInv.setItem(17, glass1);
        codeInv.setItem(18, glass1);
        codeInv.setItem(19, glass2);
        codeInv.setItem(25, glass2);
        codeInv.setItem(26, glass1);
        codeInv.setItem(27, glass1);
        codeInv.setItem(28, glass2);
        codeInv.setItem(34, glass2);
        codeInv.setItem(35, glass1);
        codeInv.setItem(22, obj);
        for(int i=36;i<45;i++){
            codeInv.setItem(i, glass1);
        }

        p.setMetadata("codeOpened", new FixedMetadataValue(Main.getInstance(), codeInv));
        p.openInventory(codeInv);
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, @NonNull String[] args) {
        return List.of("reload","<промокод>");
    }

    public static Inventory codeInv;
    public static String code;
}
