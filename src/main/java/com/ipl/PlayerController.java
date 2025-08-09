package com.ipl;

import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players = new ArrayList<>();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public List<Player> getAllPlayers() {
        return players;
    }
}
