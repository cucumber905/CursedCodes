package me.cucumber;

import me.cucumber.Commands.CodeCommand;
import me.cucumber.Commands.ViewStatsCommand;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.List;

public final class Main extends JavaPlugin {

    public static DataBase db;

    @Override
    public void onEnable() {
        db = new DataBase();
        getServer().getPluginCommand("code").setExecutor(new CodeCommand());
        getServer().getPluginCommand("code").setTabCompleter(new CodeCommand());

        getServer().getPluginCommand("viewcodestats").setTabCompleter(new ViewStatsCommand());
        getServer().getPluginCommand("viewcodestats").setExecutor(new ViewStatsCommand());

        getServer().getPluginManager().registerEvents(new Listener(), this);

        this.saveDefaultConfig();

        requiredTime = this.getConfig().getInt("time-played-required");
        codeUsed = this.getConfig().getString("code-used");
        codeError = this.getConfig().getString("code-limit");
        lackOfTime = this.getConfig().getString("code-lack-of-time");
        bypass = this.getConfig().getString("code-usage-limit-bypass");
        admin = this.getConfig().getString("admin-rights");

        ConfigurationSection cs = getConfig().getConfigurationSection("codes");
        for(String name : cs.getKeys(false)){
            codeCommands.put(name, getConfig().getStringList("codes."+name));
            codeLores.put(name, getConfig().getStringList("lores."+name));
        }
        getLogger().info("Загружено промокодов: " + codeCommands.size());
        for (String key : codeCommands.keySet()) {
            getLogger().info("Промокод: " + key);
            getLogger().info("Команды: " + codeCommands.get(key));
            getLogger().info("Лор: " + codeLores.get(key));
        }
    }

    @Override
    public void onDisable() {
    }

    public static Main getInstance(){
        return getPlugin(Main.class);
    }

    public static int requiredTime;
    public static String codeUsed;
    public static String codeError;
    public static String lackOfTime;
    public static HashMap<String, List<String>> codeCommands = new HashMap<>();
    public static HashMap<String, List<String>> codeLores = new HashMap<>();
    public static String bypass;
    public static String admin;
}
