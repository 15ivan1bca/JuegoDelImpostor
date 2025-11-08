package com.example.juegodelimpostor.model;

public class Category {
    private String name;
    private String[] words;
    
    public Category(String name, String[] words) {
        this.name = name;
        this.words = words;
    }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String[] getWords() { return words; }
    public void setWords(String[] words) { this.words = words; }
    
    public String getRandomWord() {
        if (words == null || words.length == 0) {
            return "";
        }
        int randomIndex = (int) (Math.random() * words.length);
        return words[randomIndex];
    }
}