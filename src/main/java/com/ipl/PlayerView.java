package com.ipl;

import java.util.List;

public class PlayerView {
    public void displayPlayers(List<Player> players) {
        for (Player p : players) {
            System.out.println(p);
        }
    }
}
