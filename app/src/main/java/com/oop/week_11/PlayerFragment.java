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

public class PlayerFragment extends Fragment {
    private PlayerRepository playerRepository;
    private RecyclerView recyclerView;
    private PlayerAdapter adapter;
    private Spinner teamSpinner;
    private Spinner positionSpinner;
    private List<Player> currentPlayers;
    public static PlayerFragment newInstance(PlayerRepository playerRepository) {
        PlayerFragment fragment = new PlayerFragment();
        fragment.playerRepository = playerRepository;
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_player, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        teamSpinner = view.findViewById(R.id.teamSpinner);
        positionSpinner = view.findViewById(R.id.positionSpinner);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        loadPlayers();

        adapter = new PlayerAdapter(currentPlayers);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(player -> {
            Toast.makeText(getContext(), "Player selected: " + player.getName(), Toast.LENGTH_SHORT).show();
        });

        setupTeamSpinner();
        setupPositionSpinner();

        return view;
    }

    private void loadPlayers() {
        currentPlayers = new ArrayList<>();

        CustomIterator<Player> iterator = playerRepository.getIterator();
        while (iterator.hasNext()) {
            currentPlayers.add(iterator.next());
        }
    }

    private void setupTeamSpinner() {
        List<String> teams = new ArrayList<>();
        teams.add("All Teams");

        playerRepository.getAll().stream()
                .map(Player::getTeam)
                .distinct()
                .sorted()
                .forEach(teams::add);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                getContext(), android.R.layout.simple_spinner_item, teams);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        teamSpinner.setAdapter(spinnerAdapter);

        teamSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedTeam = parent.getItemAtPosition(position).toString();
                filterPlayersByTeam(selectedTeam);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void setupPositionSpinner() {
        List<String> positions = new ArrayList<>();
        positions.add("All Positions");

        playerRepository.getAll().stream()
                .map(Player::getPosition)
                .distinct()
                .sorted()
                .forEach(positions::add);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                getContext(), android.R.layout.simple_spinner_item, positions);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        positionSpinner.setAdapter(spinnerAdapter);

        positionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedPosition = parent.getItemAtPosition(position).toString();
                filterPlayersByPosition(selectedPosition);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void filterPlayersByTeam(String team) {
        if (team.equals("All Teams")) {
            loadPlayers();
        } else {
            currentPlayers = playerRepository.filterByTeam(team);
        }

        adapter.updatePlayers(currentPlayers);
    }

    private void filterPlayersByPosition(String position) {
        if (position.equals("All Positions")) {
            String selectedTeam = teamSpinner.getSelectedItem().toString();
            filterPlayersByTeam(selectedTeam);
        } else {
            Predicate<Player> predicate = player -> player.getPosition().equals(position);
            currentPlayers = FilterUtils.filterEntities(currentPlayers, predicate);
            adapter.updatePlayers(currentPlayers);
        }
    }

    public void performSearch(String query) {
        Predicate<Player> predicate = FilterUtils.createPlayerNamePredicate(query);

        List<Player> filteredPlayers = FilterUtils.filterEntities(playerRepository.getAll(), predicate);

        currentPlayers = filteredPlayers;
        adapter.updatePlayers(currentPlayers);
    }

    public void performSort(boolean ascending) {
        List<Player> sortedPlayers = playerRepository.sortByAge(ascending);

        currentPlayers = sortedPlayers;
        adapter.updatePlayers(currentPlayers);
    }
}