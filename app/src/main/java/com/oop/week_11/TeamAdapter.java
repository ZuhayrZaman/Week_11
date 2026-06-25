package com.oop.week_11;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oop.week_11.R;
import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder> {
    private List<Team> teams;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Team team);
    }

    public TeamAdapter(List<Team> teams) {
        this.teams = teams;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void updateTeams(List<Team> teams) {
        this.teams = teams;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_team, parent, false);
        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        Team team = teams.get(position);
        holder.bind(team);
    }

    @Override
    public int getItemCount() {
        return teams.size();
    }

    class TeamViewHolder extends RecyclerView.ViewHolder {
        private TextView nameTextView;
        private TextView countryTextView;
        private TextView leagueTextView;
        private TextView stadiumTextView;
        private TextView foundingYearTextView;

        public TeamViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.nameTextView);
            countryTextView = itemView.findViewById(R.id.countryTextView);
            leagueTextView = itemView.findViewById(R.id.leagueTextView);
            stadiumTextView = itemView.findViewById(R.id.stadiumTextView);
            foundingYearTextView = itemView.findViewById(R.id.foundingYearTextView);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onItemClick(teams.get(position));
                }
            });
        }

        public void bind(Team team) {
            nameTextView.setText(team.getName());
            countryTextView.setText("Country: " + team.getCountry());
            leagueTextView.setText("League: " + team.getLeague());
            stadiumTextView.setText("Stadium: " + team.getStadium());
            foundingYearTextView.setText("Founded: " + team.getFoundingYear());
        }
    }
}