package com.example.juegodelimpostor;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import java.util.Locale;

public class SettingsActivity extends AppCompatActivity {

    private MaterialButton spanishButton;
    private MaterialButton englishButton;
    private MaterialButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        initializeViews();
        setupClickListeners();
        updateLanguageButtonStates();
    }

    private void initializeViews() {
        spanishButton = findViewById(R.id.spanishButton);
        englishButton = findViewById(R.id.englishButton);
        backButton = findViewById(R.id.backButton);
    }

    private void setupClickListeners() {
        spanishButton.setOnClickListener(v -> {
            changeLanguage("es");
        });

        englishButton.setOnClickListener(v -> {
            changeLanguage("en");
        });

        backButton.setOnClickListener(v -> finish());
    }

    private void updateLanguageButtonStates() {
        String currentLang = getResources().getConfiguration().locale.getLanguage();
        
        if ("es".equals(currentLang)) {
            spanishButton.setBackgroundColor(getColor(R.color.button_primary));
            englishButton.setBackgroundColor(getColor(R.color.card_background));
        } else {
            englishButton.setBackgroundColor(getColor(R.color.button_primary));
            spanishButton.setBackgroundColor(getColor(R.color.card_background));
        }
    }

    private void changeLanguage(String languageCode) {
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        
        Configuration config = new Configuration();
        config.locale = locale;
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
        
        // Restart the main activity to apply language change
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}