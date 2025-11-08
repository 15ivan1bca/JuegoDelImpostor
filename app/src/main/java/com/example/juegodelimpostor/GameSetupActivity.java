package com.example.juegodelimpostor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.juegodelimpostor.adapter.CategoryAdapter;
import com.example.juegodelimpostor.adapter.PlayerNameAdapter;
import com.example.juegodelimpostor.data.CategoryManager;
import com.example.juegodelimpostor.model.Category;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class GameSetupActivity extends AppCompatActivity {

    private static final int MIN_PLAYERS = 3;
    private static final int MAX_PLAYERS = 10;

    private RecyclerView categoriesRecyclerView;
    private CategoryAdapter categoryAdapter;
    private RecyclerView playerNamesRecyclerView;
    private PlayerNameAdapter playerNameAdapter;
    private MaterialButton decreasePlayersButton;
    private MaterialButton increasePlayersButton;
    private TextView playersCountText;
    private TextView playersRangeText;
    private MaterialButton startGameButton;
    private MaterialButton backButton;

    private CategoryManager categoryManager;
    private String gameMode;
    private int currentPlayerCount = 4;
    private Category selectedCategory;
    private List<String> playerNames;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_setup);

        gameMode = getIntent().getStringExtra("gameMode");
        initializeViews();
        setupRecyclerViews();
        setupClickListeners();
        updatePlayersDisplay();
    }

    private void initializeViews() {
        categoriesRecyclerView = findViewById(R.id.categoriesRecyclerView);
        playerNamesRecyclerView = findViewById(R.id.playerNamesRecyclerView);
        decreasePlayersButton = findViewById(R.id.decreasePlayersButton);
        increasePlayersButton = findViewById(R.id.increasePlayersButton);
        playersCountText = findViewById(R.id.playersCountText);
        playersRangeText = findViewById(R.id.playersRangeText);
        startGameButton = findViewById(R.id.startGameButton);
        backButton = findViewById(R.id.backButton);

        categoryManager = new CategoryManager(this);
        
        // Initialize player names list
        playerNames = new ArrayList<>();
        for (int i = 0; i < MAX_PLAYERS; i++) {
            playerNames.add("");
        }
    }

    private void setupRecyclerViews() {
        // Setup categories RecyclerView
        categoriesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        categoryAdapter = new CategoryAdapter(categoryManager.getCategories());
        categoriesRecyclerView.setAdapter(categoryAdapter);

        categoryAdapter.setOnCategoryClickListener((category, position) -> {
            selectedCategory = category;
            categoryAdapter.setSelectedPosition(position);
            updateStartButtonState();
        });

        // Setup player names RecyclerView
        playerNamesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        playerNameAdapter = new PlayerNameAdapter(playerNames, currentPlayerCount);
        playerNamesRecyclerView.setAdapter(playerNameAdapter);
    }

    private void setupClickListeners() {
        decreasePlayersButton.setOnClickListener(v -> {
            if (currentPlayerCount > MIN_PLAYERS) {
                currentPlayerCount--;
                updatePlayersDisplay();
                playerNameAdapter.updatePlayerCount(currentPlayerCount);
            }
        });

        increasePlayersButton.setOnClickListener(v -> {
            if (currentPlayerCount < MAX_PLAYERS) {
                currentPlayerCount++;
                updatePlayersDisplay();
                playerNameAdapter.updatePlayerCount(currentPlayerCount);
            }
        });

        startGameButton.setOnClickListener(v -> {
            if (selectedCategory == null) {
                Toast.makeText(this, "Please select a category", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(GameSetupActivity.this, GameActivity.class);
            intent.putExtra("gameMode", gameMode);
            intent.putExtra("playerCount", currentPlayerCount);
            intent.putExtra("categoryName", selectedCategory.getName());
            
            // Get current player names from adapter
            List<String> currentPlayerNames = playerNameAdapter.getPlayerNames();
            // Only pass the names for the current number of players
            List<String> activePlayerNames = new ArrayList<>();
            for (int i = 0; i < currentPlayerCount; i++) {
                activePlayerNames.add(currentPlayerNames.get(i));
            }
            intent.putStringArrayListExtra("playerNames", new ArrayList<>(activePlayerNames));
            
            startActivity(intent);
        });

        backButton.setOnClickListener(v -> finish());
    }

    private void updatePlayersDisplay() {
        playersCountText.setText(String.valueOf(currentPlayerCount));
        
        // Update button states
        decreasePlayersButton.setEnabled(currentPlayerCount > MIN_PLAYERS);
        increasePlayersButton.setEnabled(currentPlayerCount < MAX_PLAYERS);
        
        // Update range text
        if (currentPlayerCount == MIN_PLAYERS) {
            playersRangeText.setText(getString(R.string.min_players));
        } else if (currentPlayerCount == MAX_PLAYERS) {
            playersRangeText.setText(getString(R.string.max_players));
        } else {
            playersRangeText.setText(getString(R.string.min_players) + " - " + getString(R.string.max_players));
        }
    }

    private void updateStartButtonState() {
        boolean canStart = selectedCategory != null && 
                          currentPlayerCount >= MIN_PLAYERS && 
                          currentPlayerCount <= MAX_PLAYERS;
        startGameButton.setEnabled(canStart);
    }
}