package com.example.juegodelimpostor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private MaterialButton localGameButton;
    private MaterialButton onlineGameButton;
    private MaterialButton howToPlayButton;
    private MaterialButton settingsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        
        initializeViews();
        setupClickListeners();
    }
    
    private void initializeViews() {
        localGameButton = findViewById(R.id.localGameButton);
        onlineGameButton = findViewById(R.id.onlineGameButton);
        howToPlayButton = findViewById(R.id.howToPlayButton);
        settingsButton = findViewById(R.id.settingsButton);
    }
    
    private void setupClickListeners() {
        localGameButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GameSetupActivity.class);
            intent.putExtra("gameMode", "LOCAL");
            startActivity(intent);
        });
        
        onlineGameButton.setOnClickListener(v -> {
            // TODO: Implement online game mode
            Toast.makeText(this, "Online mode coming soon!", Toast.LENGTH_SHORT).show();
        });
        
        howToPlayButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HowToPlayActivity.class);
            startActivity(intent);
        });
        
        settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }
}