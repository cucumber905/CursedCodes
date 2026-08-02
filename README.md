# CursedCodes
Minecraft 1.21 Bukkit Plugin, which adds Promocode Mechanics for your server
## ⭐ Features ⭐
*   🏆 Promocodes
*   ☺ Statistics (DataBase, Tracking)
*   ⚙️ You can create your own codes in config.yml

## ⌨️ Commands ⌨️
*   `/code reload`
*   `/code <promocode>`
*   `/viewcodestatistic <player>`
*   `/viewcodestatistic top`

## ⚙️ Config ⚙️
```yaml
code-used: "&aВы успешно использовали промокод &c%code%&A!"
code-limit: "&c[X] Ошибка! Вы уже использовали промокод!"
code-lack-of-time: "&c[X] Ошибка! Вы недостаточно наиграли!"
time-played-required: 60 #В минутах!
code-usage-limit-bypass: "cursedcodes.bypass"
admin-rights: "cursedcodes.admin"

codes: #Для обозначения игрока используйте $player
  examplecode:
    - "time set midnight"
    - "weather rain"
    - "give $player minecraft:diamond 16"

lores: #Для каждого промо пишите свой лор, он будет в меню /code и выведется игроку после получения приза, по умолчанию ниче не пишет
  examplecode:
    - "&eСтавит ночь"
    - "&eСтавит дождливую погоду"
    - "&bДает 16 алмазов"