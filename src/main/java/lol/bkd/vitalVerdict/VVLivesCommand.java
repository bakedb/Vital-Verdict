package lol.bkd.vitalVerdict;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class VVLivesCommand implements BasicCommand {

    @Override
    public void execute(final CommandSourceStack source, final String[] args) {
        CommandSender sender = source.getSender();
        sendLives(sender);
    }

    private void sendLives(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("This command can only be run by a player.", NamedTextColor.RED));
            return;
        }
        int lives = VitalVerdict.getLives(player);
        NamedTextColor color = NamedTextColor.GRAY;
        if (lives >= VitalVerdict.getInstance().getConfig().getInt("colors.dark_green")) {
            color = NamedTextColor.DARK_GREEN;
        } else if (lives >= VitalVerdict.getInstance().getConfig().getInt("colors.green")) {
            color = NamedTextColor.GREEN;
        } else if (lives >= VitalVerdict.getInstance().getConfig().getInt("colors.yellow")) {
            color = NamedTextColor.YELLOW;
        } else if (lives >= VitalVerdict.getInstance().getConfig().getInt("colors.red")) {
            color = NamedTextColor.RED;
        }
        sender.sendMessage(Component.text("You have " + lives + " lives left.", color));
    }

    @Override
    public String permission() {
        return "vitalverdict.lives.use";
    }
}