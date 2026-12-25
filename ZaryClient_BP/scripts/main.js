import { world, system } from "@minecraft/server";
import { ActionFormData } from "@minecraft/server-ui";

const PREFIX = "§b[ZARY] §r";

function showMenu(player) {
  const form = new ActionFormData()
    .title("§l§bZARY CLIENT")
    .body("§7BEDROCK EDITION  •  BLUE UI\n\n§fВыбери действие:")
    .button("§b☀  День")
    .button("§b☁  Ясная погода")
    .button("§b⌂  Команда /spawn")
    .button("§b↻  Открыть меню снова")
    .button("§cЗакрыть");

  form.show(player).then((result) => {
    if (result.canceled) return;
    try {
      switch (result.selection) {
        case 0:
          player.runCommand("time set day");
          player.sendMessage(PREFIX + "Время установлено на день.");
          break;
        case 1:
          player.runCommand("weather clear");
          player.sendMessage(PREFIX + "Погода очищена.");
          break;
        case 2:
          player.runCommand("spawn");
          break;
        case 3:
          system.run(() => showMenu(player));
          break;
      }
    } catch {
      player.sendMessage(PREFIX + "Команда недоступна. Проверь права мира или сервера.");
    }
  }).catch(() => {});
}

world.afterEvents.playerSpawn.subscribe((event) => {
  if (!event.initialSpawn) return;
  system.runTimeout(() => showMenu(event.player), 40);
});
