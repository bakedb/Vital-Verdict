package lol.bkd.vitalVerdict;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.List;

public class VVLivesCommand implements BasicCommand {
    private static final List<String> SUBCOMMANDS = List.of("lives");

    @Override
    public void execute(final CommandSourceStack source, final String[] args) {
        CommandSender sender = source.getSender();
    }

    private void sendLives(CommandSender sender) {
        int lives = VitalVerdict.getLives((Player) sender);
        NamedTextColor color = NamedTextColor.WHITE;
        if (lives >= VitalVerdict.getInstance().getConfig().getInt("colors.dark_green")) {
            color = NamedTextColor.DARK_GREEN;
        } else if (lives >= VitalVerdict.getInstance().getConfig().getInt("colors.green")) {
            color = NamedTextColor.GREEN;
        } else if (lives >= VitalVerdict.getInstance().getConfig().getInt("colors.yellow")) {
            color = NamedTextColor.YELLOW;
        } else if (lives >= VitalVerdict.getInstance().getConfig().getInt("colors.red")) {
            color = NamedTextColor.RED;
        } else {
            color = NamedTextColor.GRAY;
        }
        sender.sendMessage(Component.text("You have " + lives + " lives left.", color));
    }

    @Override
    public String permission() {
        return "vitalverdict.lives.use";
    }
}