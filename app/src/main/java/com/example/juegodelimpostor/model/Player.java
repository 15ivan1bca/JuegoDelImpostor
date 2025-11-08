package com.example.juegodelimpostor.model;

public class Player {
    private int id;
    private String name;
    private boolean isImpostor;
    private boolean hasVoted;
    private int votesReceived;
    
    public Player(int id, String name) {
        this.id = id;
        this.name = name.isEmpty() ? "Player " + id : name;
        this.isImpostor = false;
        this.hasVoted = false;
        this.votesReceived = 0;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public boolean isImpostor() { return isImpostor; }
    public void setImpostor(boolean impostor) { isImpostor = impostor; }
    
    public boolean hasVoted() { return hasVoted; }
    public void setHasVoted(boolean hasVoted) { this.hasVoted = hasVoted; }
    
    public int getVotesReceived() { return votesReceived; }
    public void setVotesReceived(int votesReceived) { this.votesReceived = votesReceived; }
    
    public void addVote() { this.votesReceived++; }
    
    public void resetForNewGame() {
        this.isImpostor = false;
        this.hasVoted = false;
        this.votesReceived = 0;
    }
}