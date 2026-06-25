package com.oop.week_11;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oop.week_11.R;
import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {
    private List<Player> players;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Player player);
    }

    public PlayerAdapter(List<Player> players) {
        this.players = players;
    }
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
    public void updatePlayers(List<Player> players) {
        this.players = players;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_player, parent, false);
        return new PlayerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerViewHolder holder, int position) {
        Player player = players.get(position);
        holder.bind(player);
    }

    @Override
    public int getItemCount() {
        return players.size();
    }

    class PlayerViewHolder extends RecyclerView.ViewHolder {
        private TextView nameTextView;
        private TextView ageTextView;
        private TextView nationalityTextView;
        private TextView positionTextView;
        private TextView teamTextView;
        private TextView jerseyNumberTextView;

        public PlayerViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.nameTextView);
            ageTextView = itemView.findViewById(R.id.ageTextView);
            nationalityTextView = itemView.findViewById(R.id.nationalityTextView);
            positionTextView = itemView.findViewById(R.id.positionTextView);
            teamTextView = itemView.findViewById(R.id.teamTextView);
            jerseyNumberTextView = itemView.findViewById(R.id.jerseyNumberTextView);

            // Set up click listener
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onItemClick(players.get(position));
                }
            });
        }

        public void bind(Player player) {
            nameTextView.setText(player.getName());
            ageTextView.setText("Age: " + player.getAge());
            nationalityTextView.setText("Nationality: " + player.getNationality());
            positionTextView.setText("Position: " + player.getPosition());
            teamTextView.setText("Team: " + player.getTeam());
            jerseyNumberTextView.setText("Jersey: #" + player.getJerseyNumber());
        }
    }
}