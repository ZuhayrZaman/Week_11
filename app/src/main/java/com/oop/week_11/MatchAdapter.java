package com.oop.week_11;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oop.week_11.R;
import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.MatchViewHolder> {
    private List<Match> matches;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Match match);
    }

    public MatchAdapter(List<Match> matches) {
        this.matches = matches;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void updateMatches(List<Match> matches) {
        this.matches = matches;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MatchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_match, parent, false);
        return new MatchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MatchViewHolder holder, int position) {
        Match match = matches.get(position);
        holder.bind(match);
    }

    @Override
    public int getItemCount() {
        return matches.size();
    }

    class MatchViewHolder extends RecyclerView.ViewHolder {
        private TextView teamsTextView;
        private TextView scoreTextView;
        private TextView competitionTextView;
        private TextView dateTextView;
        private TextView venueTextView;

        public MatchViewHolder(@NonNull View itemView) {
            super(itemView);
            teamsTextView = itemView.findViewById(R.id.teamsTextView);
            scoreTextView = itemView.findViewById(R.id.scoreTextView);
            competitionTextView = itemView.findViewById(R.id.competitionTextView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            venueTextView = itemView.findViewById(R.id.venueTextView);

            // Set up click listener
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onItemClick(matches.get(position));
                }
            });
        }

        public void bind(Match match) {
            teamsTextView.setText(match.getHomeTeam() + " vs " + match.getAwayTeam());
            scoreTextView.setText("Score: " + match.getScore());
            competitionTextView.setText("Competition: " + match.getCompetition());
            dateTextView.setText("Date: " + match.getDate());
            venueTextView.setText("Venue: " + match.getVenue());
        }
    }
}