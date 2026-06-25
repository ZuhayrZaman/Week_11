package com.oop.week_11;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class TabAdapter extends FragmentStateAdapter {
    private static final int NUM_TABS = 3;
    private TeamRepository teamRepository;
    private PlayerRepository playerRepository;
    private MatchRepository matchRepository;
    private TeamFragment teamFragment;
    private PlayerFragment playerFragment;
    private MatchFragment matchFragment;

    public TabAdapter(FragmentActivity activity,
                      TeamRepository teamRepository,
                      PlayerRepository playerRepository,
                      MatchRepository matchRepository) {
        super(activity);
        this.teamRepository = teamRepository;
        this.playerRepository = playerRepository;
        this.matchRepository = matchRepository;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                teamFragment = TeamFragment.newInstance(teamRepository);
                return teamFragment;
            case 1:
                playerFragment = PlayerFragment.newInstance(playerRepository);
                return playerFragment;
            case 2:
                matchFragment = MatchFragment.newInstance(matchRepository);
                return matchFragment;
            default:
                throw new IllegalArgumentException("Invalid tab position: " + position);
        }
    }

    @Override
    public int getItemCount() {
        return NUM_TABS;
    }

    public void performSearch(int tabPosition, String query) {
        switch (tabPosition) {
            case 0:
                if (teamFragment != null) {
                    teamFragment.performSearch(query);
                }
                break;
            case 1:
                if (playerFragment != null) {
                    playerFragment.performSearch(query);
                }
                break;
            case 2:
                if (matchFragment != null) {
                    matchFragment.performSearch(query);
                }
                break;
        }
    }

    public void performSort(int tabPosition, boolean ascending) {
        switch (tabPosition) {
            case 0:
                if (teamFragment != null) {
                    teamFragment.performSort(ascending);
                }
                break;
            case 1:
                if (playerFragment != null) {
                    playerFragment.performSort(ascending);
                }
                break;
            case 2:
                if (matchFragment != null) {
                    matchFragment.performSort(ascending);
                }
                break;
        }
    }
}