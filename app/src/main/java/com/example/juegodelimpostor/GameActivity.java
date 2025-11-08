package com.example.juegodelimpostor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.juegodelimpostor.adapter.PlayerVoteAdapter;
import com.example.juegodelimpostor.data.CategoryManager;
import com.example.juegodelimpostor.model.Category;
import com.example.juegodelimpostor.model.Game;
import com.example.juegodelimpostor.model.Player;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

public class GameActivity extends AppCompatActivity {

    private TextView roundText;
    private TextView categoryText;
    private LinearLayout gameContent;
    private LinearLayout votingContent;
    private TextView playerTurnText;
    private TextView wordLabel;
    private TextView wordText;
    private MaterialButton nextPlayerButton;
    private MaterialButton startVotingButton;
    private RecyclerView playersVotingRecyclerView;
    private TextView voteProgressText;

    private Game game;
    private CategoryManager categoryManager;
    private PlayerVoteAdapter playerVoteAdapter;
    private int currentVotingPlayer = 0;
    private int selectedVoteTarget = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        initializeViews();
        initializeGame();
        setupClickListeners();
        updateGameDisplay();
    }

    private void initializeViews() {
        roundText = findViewById(R.id.roundText);
        categoryText = findViewById(R.id.categoryText);
        gameContent = findViewById(R.id.gameContent);
        votingContent = findViewById(R.id.votingContent);
        playerTurnText = findViewById(R.id.playerTurnText);
        wordLabel = findViewById(R.id.wordLabel);
        wordText = findViewById(R.id.wordText);
        nextPlayerButton = findViewById(R.id.nextPlayerButton);
        startVotingButton = findViewById(R.id.startVotingButton);
        playersVotingRecyclerView = findViewById(R.id.playersVotingRecyclerView);
        voteProgressText = findViewById(R.id.voteProgressText);
    }

    private void initializeGame() {
        String gameMode = getIntent().getStringExtra("gameMode");
        int playerCount = getIntent().getIntExtra("playerCount", 4);
        String categoryName = getIntent().getStringExtra("categoryName");
        ArrayList<String> playerNames = getIntent().getStringArrayListExtra("playerNames");

        categoryManager = new CategoryManager(this);
        Category selectedCategory = categoryManager.getCategoryByName(categoryName);

        if (selectedCategory == null) {
            finish();
            return;
        }

        Game.GameMode mode = gameMode.equals("LOCAL") ? Game.GameMode.LOCAL : Game.GameMode.ONLINE;
        
        // Create game with custom names if provided, otherwise use default constructor
        if (playerNames != null && !playerNames.isEmpty()) {
            game = new Game(playerNames, selectedCategory, mode);
        } else {
            game = new Game(playerCount, selectedCategory, mode);
        }
    }

    private void setupClickListeners() {
        nextPlayerButton.setOnClickListener(v -> {
            game.nextPlayer();
            updateGameDisplay();
        });

        startVotingButton.setOnClickListener(v -> {
            game.startVotingPhase();
            setupVotingPhase();
        });
    }

    private void updateGameDisplay() {
        roundText.setText(getString(R.string.round_number, game.getCurrentRound()));
        categoryText.setText(game.getCurrentCategory().getName());
        
        Player currentPlayer = game.getCurrentPlayer();
        playerTurnText.setText(currentPlayer.getName() + "'s turn");
        
        if (currentPlayer.isImpostor()) {
            wordLabel.setText(getString(R.string.you_are_impostor));
            wordText.setText("???");
            wordText.setTextColor(getColor(R.color.impostor_red));
        } else {
            wordLabel.setText(getString(R.string.your_word));
            wordText.setText(game.getCurrentWord());
            wordText.setTextColor(getColor(R.color.text_accent));
        }
        
        // Show start voting button after minimum rounds (e.g., round 2)
        startVotingButton.setVisibility(game.getCurrentRound() >= 2 ? View.VISIBLE : View.GONE);
    }

    private void setupVotingPhase() {
        gameContent.setVisibility(View.GONE);
        votingContent.setVisibility(View.VISIBLE);
        
        currentVotingPlayer = 0;
        setupVotingRecyclerView();
        updateVotingDisplay();
    }

    private void setupVotingRecyclerView() {
        playersVotingRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        playerVoteAdapter = new PlayerVoteAdapter(game.getPlayers());
        playersVotingRecyclerView.setAdapter(playerVoteAdapter);

        playerVoteAdapter.setOnPlayerVoteClickListener((player, position) -> {
            if (currentVotingPlayer < game.getPlayers().size()) {
                selectedVoteTarget = player.getId();
                playerVoteAdapter.setSelectedPosition(position);
                
                // Show confirm button or auto-confirm vote
                confirmVote();
            }
        });
    }

    private void confirmVote() {
        if (selectedVoteTarget != -1 && currentVotingPlayer < game.getPlayers().size()) {
            Player voter = game.getPlayers().get(currentVotingPlayer);
            game.castVote(voter.getId(), selectedVoteTarget);
            
            currentVotingPlayer++;
            selectedVoteTarget = -1;
            playerVoteAdapter.setSelectedPosition(-1);
            playerVoteAdapter.updateVotes();
            
            if (currentVotingPlayer >= game.getPlayers().size()) {
                // All players have voted, show results
                showGameResults();
            } else {
                updateVotingDisplay();
            }
        }
    }

    private void updateVotingDisplay() {
        if (currentVotingPlayer < game.getPlayers().size()) {
            Player currentVoter = game.getPlayers().get(currentVotingPlayer);
            voteProgressText.setText(currentVoter.getName() + " is voting... (" + 
                    game.getTotalVotesCast() + "/" + game.getPlayers().size() + ")");
        } else {
            voteProgressText.setText(getString(R.string.votes_cast, game.getTotalVotesCast(), game.getPlayers().size()));
        }
    }

    private void showGameResults() {
        Game.GameResult result = game.checkGameResult();
        
        Intent intent = new Intent(this, GameResultsActivity.class);
        intent.putExtra("gameResult", result.name());
        intent.putExtra("impostorId", game.getImpostor().getId());
        intent.putExtra("impostorName", game.getImpostor().getName());
        intent.putExtra("secretWord", game.getCurrentWord());
        intent.putExtra("categoryName", game.getCurrentCategory().getName());
        intent.putExtra("gameMode", getIntent().getStringExtra("gameMode"));
        intent.putExtra("playerCount", game.getPlayers().size());
        
        startActivity(intent);
        finish();
    }
}