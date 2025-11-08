package com.example.juegodelimpostor.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.juegodelimpostor.R;
import com.example.juegodelimpostor.model.Player;
import java.util.List;

public class PlayerVoteAdapter extends RecyclerView.Adapter<PlayerVoteAdapter.PlayerVoteViewHolder> {
    private List<Player> players;
    private int selectedPosition = -1;
    private OnPlayerVoteClickListener listener;

    public interface OnPlayerVoteClickListener {
        void onPlayerVoteClick(Player player, int position);
    }

    public PlayerVoteAdapter(List<Player> players) {
        this.players = players;
    }

    public void setOnPlayerVoteClickListener(OnPlayerVoteClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public PlayerVoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_player_vote, parent, false);
        return new PlayerVoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerVoteViewHolder holder, int position) {
        Player player = players.get(position);
        holder.bind(player, position);
    }

    @Override
    public int getItemCount() {
        return players.size();
    }

    public void setSelectedPosition(int position) {
        int previousSelected = selectedPosition;
        selectedPosition = position;
        
        if (previousSelected != -1) {
            notifyItemChanged(previousSelected);
        }
        if (selectedPosition != -1) {
            notifyItemChanged(selectedPosition);
        }
    }

    public void updateVotes() {
        notifyDataSetChanged();
    }

    class PlayerVoteViewHolder extends RecyclerView.ViewHolder {
        private TextView playerName;
        private TextView voteCount;
        private TextView selectedIndicator;

        public PlayerVoteViewHolder(@NonNull View itemView) {
            super(itemView);
            playerName = itemView.findViewById(R.id.playerName);
            voteCount = itemView.findViewById(R.id.voteCount);
            selectedIndicator = itemView.findViewById(R.id.selectedIndicator);
        }

        public void bind(Player player, int position) {
            playerName.setText(player.getName());
            voteCount.setText("Votes: " + player.getVotesReceived());
            
            // Show/hide selected indicator
            if (position == selectedPosition) {
                selectedIndicator.setVisibility(View.VISIBLE);
                itemView.setBackgroundColor(itemView.getContext().getColor(R.color.background_secondary));
            } else {
                selectedIndicator.setVisibility(View.GONE);
                itemView.setBackgroundColor(itemView.getContext().getColor(R.color.card_background));
            }

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onPlayerVoteClick(player, position);
                }
            });
        }
    }
}