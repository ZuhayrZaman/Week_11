package com.oop.week_11;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.SearchView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.oop.week_11.R;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private SearchView searchView;
    private TeamRepository teamRepository;
    private PlayerRepository playerRepository;
    private MatchRepository matchRepository;
    private TabAdapter tabAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeRepositories();

        setupViewPager();
    }

    private void initializeRepositories() {
        DataProvider<Team> teamDataProvider = new DataProvider<>();
        DataProvider<Player> playerDataProvider = new DataProvider<>();
        DataProvider<Match> matchDataProvider = new DataProvider<>();

        teamRepository = new TeamRepository();
        playerRepository = new PlayerRepository();
        matchRepository = new MatchRepository();

        for (Team team : teamDataProvider.createSampleTeams()) {
            teamRepository.add(team);
        }

        for (Player player : playerDataProvider.createSamplePlayers()) {
            playerRepository.add(player);
        }

        for (Match match : matchDataProvider.createSampleMatches()) {
            matchRepository.add(match);
        }
    }

    private void setupViewPager() {
        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabLayout);

        tabAdapter = new TabAdapter(this, teamRepository, playerRepository, matchRepository);
        viewPager.setAdapter(tabAdapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText("Teams");
                    break;
                case 1:
                    tab.setText("Players");
                    break;
                case 2:
                    tab.setText("Matches");
                    break;
            }
        }).attach();

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (searchView != null && !searchView.isIconified()) {
                    searchView.setIconified(true);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);

        MenuItem searchItem = menu.findItem(R.id.action_search);
        searchView = (SearchView) searchItem.getActionView();
        searchView.setQueryHint("Search...");

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                performSearch(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                performSearch(newText);
                return true;
            }
        });

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_sort_asc) {
            performSort(true);
            return true;
        } else if (id == R.id.action_sort_desc) {
            performSort(false);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void performSearch(String query) {
        int currentTab = tabLayout.getSelectedTabPosition();

        tabAdapter.performSearch(currentTab, query);
    }

    private void performSort(boolean ascending) {
        int currentTab = tabLayout.getSelectedTabPosition();

        tabAdapter.performSort(currentTab, ascending);
    }
}