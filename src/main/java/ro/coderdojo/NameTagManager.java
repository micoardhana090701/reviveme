package ro.coderdojo;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class NameTagManager {

    private static final String TEAM_NAME = "reviveme_knocked";

    private static Team getTeam() {
        Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
        Team team = board.getTeam(TEAM_NAME);

        if (team == null) {
            team = board.registerNewTeam(TEAM_NAME);
            team.setSuffix(" §c[KNOCKED]");
            team.setColor(ChatColor.RED);
            team.setOption(Team.Option.NAME_TAG_VISIBILITY, Team.OptionStatus.ALWAYS);
        }
        return team;
    }

    public static void add(Player player) {
        getTeam().addEntry(player.getName());
    }

    public static void remove(Player player) {
        Team team = Bukkit.getScoreboardManager()
                .getMainScoreboard()
                .getTeam(TEAM_NAME);

        if (team != null) {
            team.removeEntry(player.getName());
        }
    }
}