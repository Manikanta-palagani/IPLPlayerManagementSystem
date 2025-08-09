package com.ipl;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();
        PlayerView view = new PlayerView();

        controller.addPlayer(new Player(1, "Virat Kohli", "RCB", "Batsman", 973, 0));
        controller.addPlayer(new Player(2, "Jasprit Bumrah", "MI", "Bowler", 50, 27));

        view.displayPlayers(controller.getAllPlayers());
    }
}
