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

public class MatchFragment extends Fragment {
    private MatchRepository matchRepository;
    private RecyclerView recyclerView;
    private MatchAdapter adapter;
    private Spinner competitionSpinner;
    private List<Match> currentMatches;

    public static MatchFragment newInstance(MatchRepository matchRepository) {
        MatchFragment fragment = new MatchFragment();
        fragment.matchRepository = matchRepository;
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_match, container, false);
        recyclerView = view.findViewById(R.id.recyclerView);
        competitionSpinner = view.findViewById(R.id.competitionSpinner);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        loadMatches();
        adapter = new MatchAdapter(currentMatches);
        recyclerView.setAdapter(adapter);
        adapter.setOnItemClickListener(match -> {
            Toast.makeText(getContext(), "Match selected: " + match.getName(), Toast.LENGTH_SHORT).show();
        });
        setupCompetitionSpinner();
        return view;
    }

    private void loadMatches() {
        currentMatches = new ArrayList<>();
        CustomIterator<Match> iterator = matchRepository.getIterator();
        while (iterator.hasNext()) {
            currentMatches.add(iterator.next());
        }
    }

    private void setupCompetitionSpinner() {
        List<String> competitions = new ArrayList<>();
        competitions.add("All Competitions"); // Default option
        matchRepository.getAll().stream()
                .map(Match::getCompetition)
                .distinct()
                .sorted()
                .forEach(competitions::add);
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                getContext(), android.R.layout.simple_spinner_item, competitions);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        competitionSpinner.setAdapter(spinnerAdapter);

        competitionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedCompetition = parent.getItemAtPosition(position).toString();
                filterMatchesByCompetition(selectedCompetition);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void filterMatchesByCompetition(String competition) {
        if (competition.equals("All Competitions")) {
            loadMatches();
        } else {
            currentMatches = matchRepository.filterByCompetition(competition);
        }
        adapter.updateMatches(currentMatches);
    }

    public void performSearch(String query) {
        Predicate<Match> predicate = FilterUtils.createMatchTeamPredicate(query);
        List<Match> filteredMatches = FilterUtils.filterEntities(matchRepository.getAll(), predicate);
        currentMatches = filteredMatches;
        adapter.updateMatches(currentMatches);
    }

    public void performSort(boolean ascending) {
        List<Match> sortedMatches = matchRepository.sortByDate(ascending);
        currentMatches = sortedMatches;
        adapter.updateMatches(currentMatches);
    }
}