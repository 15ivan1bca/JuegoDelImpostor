package com.example.juegodelimpostor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.juegodelimpostor.model.Game;
import com.google.android.material.button.MaterialButton;

public class GameResultsActivity extends AppCompatActivity {

    private TextView resultText;
    private TextView impostorRevealText;
    private TextView wordRevealText;
    private MaterialButton playAgainButton;
    private MaterialButton mainMenuButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_results);

        initializeViews();
        displayResults();
        setupClickListeners();
    }

    private void initializeViews() {
        resultText = findViewById(R.id.resultText);
        impostorRevealText = findViewById(R.id.impostorRevealText);
        wordRevealText = findViewById(R.id.wordRevealText);
        playAgainButton = findViewById(R.id.playAgainButton);
        mainMenuButton = findViewById(R.id.mainMenuButton);
    }

    private void displayResults() {
        String gameResultString = getIntent().getStringExtra("gameResult");
        int impostorId = getIntent().getIntExtra("impostorId", 1);
        String impostorName = getIntent().getStringExtra("impostorName");
        String secretWord = getIntent().getStringExtra("secretWord");

        Game.GameResult gameResult = Game.GameResult.valueOf(gameResultString);

        // Set result text and color
        if (gameResult == Game.GameResult.IMPOSTOR_WINS) {
            resultText.setText(getString(R.string.impostor_wins));
            resultText.setTextColor(getColor(R.color.impostor_red));
        } else {
            resultText.setText(getString(R.string.innocents_win));
            resultText.setTextColor(getColor(R.color.innocent_blue));
        }

        // Set reveal texts - use custom name if available, otherwise use ID
        String impostorText = impostorName != null && !impostorName.equals("Player " + impostorId) 
            ? "The impostor was " + impostorName
            : getString(R.string.impostor_was, impostorId);
        impostorRevealText.setText(impostorText);
        
        wordRevealText.setText(getString(R.string.the_word_was, secretWord));
    }

    private void setupClickListeners() {
        playAgainButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, GameSetupActivity.class);
            intent.putExtra("gameMode", getIntent().getStringExtra("gameMode"));
            startActivity(intent);
            finish();
        });

        mainMenuButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}