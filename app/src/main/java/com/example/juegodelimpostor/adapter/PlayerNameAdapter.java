package com.example.juegodelimpostor.adapter;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.juegodelimpostor.R;
import com.google.android.material.textfield.TextInputEditText;
import java.util.List;

public class PlayerNameAdapter extends RecyclerView.Adapter<PlayerNameAdapter.PlayerNameViewHolder> {
    private List<String> playerNames;
    private int playerCount;

    public PlayerNameAdapter(List<String> playerNames, int playerCount) {
        this.playerNames = playerNames;
        this.playerCount = playerCount;
    }

    @NonNull
    @Override
    public PlayerNameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_player_name, parent, false);
        return new PlayerNameViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerNameViewHolder holder, int position) {
        holder.bind(position + 1, playerNames.get(position));
    }

    @Override
    public int getItemCount() {
        return playerCount;
    }

    public void updatePlayerCount(int newCount) {
        int oldCount = this.playerCount;
        this.playerCount = newCount;
        
        // Adjust the list size
        while (playerNames.size() < newCount) {
            playerNames.add("");
        }
        while (playerNames.size() > newCount) {
            playerNames.remove(playerNames.size() - 1);
        }
        
        if (newCount > oldCount) {
            notifyItemRangeInserted(oldCount, newCount - oldCount);
        } else if (newCount < oldCount) {
            notifyItemRangeRemoved(newCount, oldCount - newCount);
        }
    }

    public List<String> getPlayerNames() {
        return playerNames;
    }

    class PlayerNameViewHolder extends RecyclerView.ViewHolder {
        private TextView playerLabel;
        private TextInputEditText playerNameInput;

        public PlayerNameViewHolder(@NonNull View itemView) {
            super(itemView);
            playerLabel = itemView.findViewById(R.id.playerLabel);
            playerNameInput = itemView.findViewById(R.id.playerNameInput);
        }

        public void bind(int playerNumber, String currentName) {
            playerLabel.setText("Player " + playerNumber + ":");
            
            // Remove previous TextWatcher to avoid conflicts
            if (playerNameInput.getTag() instanceof TextWatcher) {
                playerNameInput.removeTextChangedListener((TextWatcher) playerNameInput.getTag());
            }
            
            playerNameInput.setText(currentName);
            
            String hint = itemView.getContext().getString(R.string.player_name_hint, playerNumber);
            playerNameInput.setHint(hint);
            
            TextWatcher textWatcher = new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {}

                @Override
                public void afterTextChanged(Editable s) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        playerNames.set(position, s.toString().trim());
                    }
                }
            };
            
            playerNameInput.addTextChangedListener(textWatcher);
            playerNameInput.setTag(textWatcher);
        }
    }
}