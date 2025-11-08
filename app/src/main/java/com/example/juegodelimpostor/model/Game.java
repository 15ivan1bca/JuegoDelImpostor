package com.example.juegodelimpostor.model;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Game {
    private List<Player> players;
    private Category currentCategory;
    private String currentWord;
    private Player impostor;
    private int currentPlayerIndex;
    private int currentRound;
    private boolean isVotingPhase;
    private boolean gameEnded;
    private Player winner;
    private GameMode gameMode;
    
    public enum GameMode {
        LOCAL, ONLINE
    }
    
    public enum GameResult {
        IMPOSTOR_WINS, INNOCENTS_WIN, ONGOING
    }
    
    public Game(int numberOfPlayers, Category category, GameMode gameMode) {
        this.players = new ArrayList<>();
        this.currentCategory = category;
        this.currentWord = category.getRandomWord();
        this.currentPlayerIndex = 0;
        this.currentRound = 1;
        this.isVotingPhase = false;
        this.gameEnded = false;
        this.gameMode = gameMode;
        
        // Initialize players with default names
        for (int i = 1; i <= numberOfPlayers; i++) {
            players.add(new Player(i, ""));
        }
        
        // Choose random impostor
        chooseImpostor();
    }
    
    public Game(List<String> playerNames, Category category, GameMode gameMode) {
        this.players = new ArrayList<>();
        this.currentCategory = category;
        this.currentWord = category.getRandomWord();
        this.currentPlayerIndex = 0;
        this.currentRound = 1;
        this.isVotingPhase = false;
        this.gameEnded = false;
        this.gameMode = gameMode;
        
        // Initialize players with custom names
        for (int i = 0; i < playerNames.size(); i++) {
            players.add(new Player(i + 1, playerNames.get(i)));
        }
        
        // Choose random impostor
        chooseImpostor();
    }
    
    private void chooseImpostor() {
        Random random = new Random();
        int impostorIndex = random.nextInt(players.size());
        impostor = players.get(impostorIndex);
        impostor.setImpostor(true);
    }
    
    public void nextPlayer() {
        if (!isVotingPhase) {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            if (currentPlayerIndex == 0) {
                currentRound++;
            }
        }
    }
    
    public void startVotingPhase() {
        isVotingPhase = true;
        // Reset all votes
        for (Player player : players) {
            player.setHasVoted(false);
            player.setVotesReceived(0);
        }
    }
    
    public void castVote(int voterId, int targetId) {
        Player voter = getPlayerById(voterId);
        Player target = getPlayerById(targetId);
        
        if (voter != null && target != null && !voter.hasVoted()) {
            voter.setHasVoted(true);
            target.addVote();
        }
    }
    
    public GameResult checkGameResult() {
        if (!isVotingPhase || !allPlayersVoted()) {
            return GameResult.ONGOING;
        }
        
        // Find player with most votes
        Player mostVotedPlayer = players.get(0);
        for (Player player : players) {
            if (player.getVotesReceived() > mostVotedPlayer.getVotesReceived()) {
                mostVotedPlayer = player;
            }
        }
        
        gameEnded = true;
        
        if (mostVotedPlayer.isImpostor()) {
            return GameResult.INNOCENTS_WIN;
        } else {
            return GameResult.IMPOSTOR_WINS;
        }
    }
    
    public boolean allPlayersVoted() {
        for (Player player : players) {
            if (!player.hasVoted()) {
                return false;
            }
        }
        return true;
    }
    
    private Player getPlayerById(int id) {
        for (Player player : players) {
            if (player.getId() == id) {
                return player;
            }
        }
        return null;
    }
    
    public void resetGame() {
        currentPlayerIndex = 0;
        currentRound = 1;
        isVotingPhase = false;
        gameEnded = false;
        currentWord = currentCategory.getRandomWord();
        
        for (Player player : players) {
            player.resetForNewGame();
        }
        
        chooseImpostor();
    }
    
    // Getters
    public List<Player> getPlayers() { return players; }
    public Category getCurrentCategory() { return currentCategory; }
    public String getCurrentWord() { return currentWord; }
    public Player getImpostor() { return impostor; }
    public Player getCurrentPlayer() { return players.get(currentPlayerIndex); }
    public int getCurrentRound() { return currentRound; }
    public boolean isVotingPhase() { return isVotingPhase; }
    public boolean isGameEnded() { return gameEnded; }
    public GameMode getGameMode() { return gameMode; }
    public int getTotalVotesCast() {
        int count = 0;
        for (Player player : players) {
            if (player.hasVoted()) count++;
        }
        return count;
    }
}