package game;

public class GameManager {

    private static final GameManager instance = new GameManager();

    private Player player;
    private Room currentRoom;

    private GameManager() {

    }

    public static GameManager getInstance() {
        return instance;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }
}