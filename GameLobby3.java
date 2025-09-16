import java.util.ArrayList;
import java.util.List;

// Player interface
interface Player {
    void joinGame();
    void leaveGame();
    void sendMessage(String message);
    void receiveMessage(String message);
    String getPlayerType();
    String getName();
}

// AbstractPlayer class
abstract class AbstractPlayer implements Player {
    protected String name;
    protected GameLobby lobby;

    public AbstractPlayer(String name, GameLobby lobby) {
        this.name = name;
        this.lobby = lobby;
    }

    @Override
    public void sendMessage(String message) {
        lobby.sendMessage(message, this);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println("[" + name + "] received: \"" + message + "\"");
    }

    @Override
    public String getName() {
        return name;
    }

    public abstract String getPlayerType();
}

// HumanPlayer class
class HumanPlayer extends AbstractPlayer {
    public HumanPlayer(String name, GameLobby lobby) {
        super(name, lobby);
    }

    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
    }

    @Override
    public String getPlayerType() {
        return "HumanPlayer";
    }
}

// AIPlayer class
class AIPlayer extends AbstractPlayer {
    public AIPlayer(String name, GameLobby lobby) {
        super(name, lobby);
    }

    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
    }

    @Override
    public String getPlayerType() {
        return "AIPlayer";
    }
}

// Spectator class
class Spectator extends AbstractPlayer {
    public Spectator(String name, GameLobby lobby) {
        super(name, lobby);
    }

    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
    }

    @Override
    public String getPlayerType() {
        return "Spectator";
    }
}

// AdminPlayer class
class AdminPlayer extends AbstractPlayer {
    public AdminPlayer(String name, GameLobby lobby) {
        super(name, lobby);
    }

    @Override
    public void joinGame() {
        lobby.registerPlayer(this);
    }

    @Override
    public void leaveGame() {
        lobby.removePlayer(this);
    }

    @Override
    public String getPlayerType() {
        return "AdminPlayer";
    }

    public void kickPlayer(String name) {
        lobby.kickPlayer(name, this);
    }
}

// PlayerFactory class
class PlayerFactory {
    public static Player createPlayer(String type, String name, GameLobby lobby) {
        switch (type.toLowerCase()) {
            case "human":
                return new HumanPlayer(name, lobby);
            case "ai":
                return new AIPlayer(name, lobby);
            case "spectator":
                return new Spectator(name, lobby);
            case "admin":
                return new AdminPlayer(name, lobby);
            default:
                throw new IllegalArgumentException("Unknown player type: " + type);
        }
    }
}

class GameLobby {
    private List<Player> players;

    public GameLobby() {
        this.players = new ArrayList<>();
    }

    public void registerPlayer(Player player) {
        players.add(player);
        System.out.println("[GameLobby] " + player.getPlayerType() + " " + player.getName() + " has joined the lobby.");
    }

    public void removePlayer(Player player) {
        players.remove(player);
        System.out.println("[GameLobby] " + player.getPlayerType() + " " + player.getName() + " has left the lobby.");
    }

    public void sendMessage(String message, Player sender) {
        if (sender.getPlayerType().equals("Spectator")) {
            System.out.println("[GameLobby] Spectators cannot send messages.");
            return;
        }

        System.out.println("[" + sender.getName() + "] sends: \"" + message + "\"");
        System.out.println("[GameLobby] Message from " + sender.getName() + ": \"" + message + "\"");

        for (Player player : players) {
            if (player != sender) {
                player.receiveMessage(message);
            }
        }
    }

    public void startMatch() {
        long activePlayerCount = players.stream()
                .filter(p -> p.getPlayerType().equals("HumanPlayer") || p.getPlayerType().equals("AIPlayer"))
                .count();

        if (activePlayerCount < 2) {
            System.out.println("[GameLobby] Not enough players to start a match.");
            return;
        }

        StringBuilder playerList = new StringBuilder();
        for (Player player : players) {
            if (player.getPlayerType().equals("HumanPlayer") || player.getPlayerType().equals("AIPlayer")) {
                if (playerList.length() > 0) {
                    playerList.append(", ");
                }
                playerList.append(player.getName());
            }
        }
        System.out.println("[GameLobby] Starting game with players: " + playerList);
    }

    public void kickPlayer(String name, AdminPlayer admin) {
        Player target = players.stream()
                .filter(p -> p.getName().equals(name))
                .findFirst()
                .orElse(null);

        if (target == null || name.equals(admin.getName())) {
            System.out.println("[GameLobby] Player " + name + " not found.");
            return;
        }

        System.out.println("[GameLobby] Admin " + admin.getName() + " kicked " + target.getPlayerType() + " " + name + " from the lobby.");
        removePlayer(target);
    }
}