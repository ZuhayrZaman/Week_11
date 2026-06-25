package com.oop.week_11;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oop.week_11.R;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class TeamFragment extends Fragment {
    private TeamRepository teamRepository;
    private RecyclerView recyclerView;
    private TeamAdapter adapter;
    private Spinner leagueSpinner;
    private List<Team> currentTeams;

    public static TeamFragment newInstance(TeamRepository teamRepository) {
        TeamFragment fragment = new TeamFragment();
        fragment.teamRepository = teamRepository;
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_team, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        leagueSpinner = view.findViewById(R.id.leagueSpinner);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        loadTeams();

        adapter = new TeamAdapter(currentTeams);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(team -> {
            Toast.makeText(getContext(), "Team selected: " + team.getName(), Toast.LENGTH_SHORT).show();
        });

        setupLeagueSpinner();

        return view;
    }

    private void loadTeams() {
        currentTeams = new ArrayList<>();

        CustomIterator<Team> iterator = teamRepository.getIterator();
        while (iterator.hasNext()) {
            currentTeams.add(iterator.next());
        }
    }

    private void setupLeagueSpinner() {
        List<String> leagues = new ArrayList<>();
        leagues.add("All Leagues");

        teamRepository.getAll().stream()
                .map(Team::getLeague)
                .distinct()
                .sorted()
                .forEach(leagues::add);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                getContext(), android.R.layout.simple_spinner_item, leagues);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        leagueSpinner.setAdapter(spinnerAdapter);

        leagueSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedLeague = parent.getItemAtPosition(position).toString();
                filterTeamsByLeague(selectedLeague);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void filterTeamsByLeague(String league) {
        if (league.equals("All Leagues")) {
            loadTeams();
        } else {
            currentTeams = teamRepository.filterByLeague(league);
        }

        adapter.updateTeams(currentTeams);
    }

    public void performSearch(String query) {
        Predicate<Team> predicate = FilterUtils.createTeamNamePredicate(query);

        List<Team> filteredTeams = FilterUtils.filterEntities(teamRepository.getAll(), predicate);

        currentTeams = filteredTeams;
        adapter.updateTeams(currentTeams);
    }

    public void performSort(boolean ascending) {
        List<Team> sortedTeams = teamRepository.sortByFoundingYear(ascending);

        currentTeams = sortedTeams;
        adapter.updateTeams(currentTeams);
    }
}