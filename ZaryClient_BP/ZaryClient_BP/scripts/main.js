import { world, system } from "@minecraft/server";
import { ActionFormData } from "@minecraft/server-ui";

function openZaryMenu(player) {
    const menu = new ActionFormData()
        .title("§bZARY CLIENT")
        .body(
            "§7BEDROCK EDITION\n\n" +
            "§fWelcome to Zary Client!\n" +
            "§7Select an action below."
        )
        .button("§bSet Day")
        .button("§bClear Weather")
        .button("§bSpawn")
        .button("§cClose");

    menu.show(player).then(response => {
        if (response.canceled) return;

        try {
            switch (response.selection) {
                case 0:
                    player.runCommand("time set day");
                    player.sendMessage("§b[ZARY] §fDay enabled!");
                    break;

                case 1:
                    player.runCommand("weather clear");
                    player.sendMessage("§b[ZARY] §fWeather cleared!");
                    break;

                case 2:
                    try {
                        player.runCommand("spawn");
                    } catch {
                        player.sendMessage(
                            "§b[ZARY] §fThis server does not support /spawn."
                        );
                    }
                    break;
            }
        } catch (error) {
            player.sendMessage(
                "§c[ZARY] Action unavailable. Check world permissions."
            );
        }
    }).catch(() => {});
}

// Show menu when a player joins the world
world.afterEvents.playerSpawn.subscribe(event => {
    if (event.initialSpawn) {
        system.runTimeout(() => {
            openZaryMenu(event.player);
        }, 40);
    }
});
